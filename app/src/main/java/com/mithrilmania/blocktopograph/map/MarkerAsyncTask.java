package com.mithrilmania.blocktopograph.map;

import android.os.AsyncTask;
import android.view.ViewGroup;
import android.view.ViewParent;

import com.mithrilmania.blocktopograph.Log;
import com.mithrilmania.blocktopograph.WorldActivityInterface;
import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.chunk.Chunk;
import com.mithrilmania.blocktopograph.chunk.NBTChunkData;
import com.mithrilmania.blocktopograph.map.marker.AbstractMarker;
import com.mithrilmania.blocktopograph.nbt.convert.DataConverter;
import com.mithrilmania.blocktopograph.nbt.tags.CompoundTag;
import com.mithrilmania.blocktopograph.nbt.tags.FloatTag;
import com.mithrilmania.blocktopograph.nbt.tags.IntTag;
import com.mithrilmania.blocktopograph.nbt.tags.ListTag;
import com.mithrilmania.blocktopograph.nbt.tags.StringTag;
import com.mithrilmania.blocktopograph.nbt.tags.Tag;

import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/**
 * Load the NBT of the chunks and output the markers, async with both map-rendering and UI
 */
public class MarkerAsyncTask extends AsyncTask<Void, AbstractMarker, Void> {

    private final WeakReference<WorldActivityInterface> worldProvider;

    private final int minChunkX, minChunkZ, maxChunkX, maxChunkZ;
    private final Dimension dimension;


    public MarkerAsyncTask(WorldActivityInterface worldProvider, int minChunkX, int minChunkZ,
                           int maxChunkX, int maxChunkZ, Dimension dimension) {
        this.minChunkX = minChunkX;
        this.minChunkZ = minChunkZ;
        this.maxChunkX = maxChunkX;
        this.maxChunkZ = maxChunkZ;
        this.dimension = dimension;

        this.worldProvider = new WeakReference<>(worldProvider);
    }

    @Override
    protected Void doInBackground(Void... v) {

        int cX, cZ;
        for (cZ = minChunkZ; cZ < maxChunkZ; cZ++) {
            for (cX = minChunkX; cX < maxChunkX; cX++) {
                loadEntityMarkers(cX, cZ);
                loadTileEntityMarkers(cX, cZ);
                loadCustomMarkers(cX, cZ);
            }
        }

        return null;
    }

    private void loadEntityMarkers(int chunkX, int chunkZ) {
        boolean foundLegacy = false;
        try {
            WorldData worldData = worldProvider.get().getWorld().getWorldData();
            Chunk chunk = worldData.getChunk(chunkX, chunkZ, dimension);

            NBTChunkData entityData = chunk != null ? chunk.getEntity() : null;

            if (entityData != null) {
                entityData.load();
                if (entityData.tags != null && !entityData.tags.isEmpty()) {
                    for (Tag tag : entityData.tags) {
                        if (tag instanceof CompoundTag) {
                            publishEntityTag((CompoundTag) tag);
                            foundLegacy = true;
                        }
                    }
                }
            }
        } catch (Exception e) {
            Log.d(this, e);
        }
        // 1.18.20+ stores actors under digp + actorprefix records instead of the legacy Entity record.
        if (!foundLegacy) {
            loadModernEntityMarkers(chunkX, chunkZ);
        }
    }

    private void loadModernEntityMarkers(int chunkX, int chunkZ) {
        try {
            WorldData worldData = worldProvider.get().getWorld().getWorldData();
            byte[] digest = worldData.getActorDigest(chunkX, chunkZ, dimension);
            if (digest == null || digest.length < 8) return;
            for (int i = 0; i + 8 <= digest.length; i += 8) {
                byte[] token = Arrays.copyOfRange(digest, i, i + 8);
                byte[] payload = worldData.getActorData(token);
                if (payload == null || payload.length == 0) continue;
                List<Tag> tags = DataConverter.read(payload);
                for (Tag tag : tags) {
                    if (tag instanceof CompoundTag) {
                        CompoundTag compoundTag = (CompoundTag) tag;
                        // Only show actors that actually belong to this chunk.
                        Tag posTag = compoundTag.getChildTagByKey("Pos");
                        if (!(posTag instanceof ListTag)) continue;
                        List<Tag> pos = ((ListTag) posTag).getValue();
                        if (pos == null || pos.size() < 3) continue;
                        double xd = ((Number) pos.get(0).getValue()).doubleValue();
                        double zd = ((Number) pos.get(2).getValue()).doubleValue();
                        if (((int) Math.floor(xd)) >> 4 != chunkX || ((int) Math.floor(zd)) >> 4 != chunkZ) continue;
                        publishEntityTag(compoundTag);
                    }
                }
            }
        } catch (Exception e) {
            Log.d(this, e);
        }
    }

    private void publishEntityTag(CompoundTag compoundTag) {
        Entity e = null;
        {
            Tag idTag = compoundTag.getChildTagByKey("id");
            if (idTag instanceof IntTag) {
                Integer id = ((IntTag) idTag).getValue();
                if (id != null) e = Entity.getEntity(id);
            }
        }
        if (e == null) {
            Tag idenTag = compoundTag.getChildTagByKey("identifier");
            if (idenTag instanceof StringTag) {
                String identifier = ((StringTag) idenTag).getValue();
                if (identifier != null) e = Entity.getEntity(identifier);
            }
        }
        if (e == null) e = Entity.UNKNOWN;
        Tag posTag = compoundTag.getChildTagByKey("Pos");
        if (!(posTag instanceof ListTag)) return;
        List<Tag> pos = ((ListTag) posTag).getValue();
        if (pos == null || pos.size() < 3 || pos.get(0).getValue() == null) return;
        float xf = ((Number) pos.get(0).getValue()).floatValue();
        float yf = ((Number) pos.get(1).getValue()).floatValue();
        float zf = ((Number) pos.get(2).getValue()).floatValue();
        this.publishProgress(new AbstractMarker(Math.round(xf), Math.round(yf), Math.round(zf), dimension, e, false));
    }

    private void loadTileEntityMarkers(int chunkX, int chunkZ) {
        try {
            Chunk chunk = worldProvider.get().getWorld().getWorldData()
                    .getChunk(chunkX, chunkZ, dimension);

            NBTChunkData tileEntityData = chunk.getBlockEntity();

            if (tileEntityData == null) return;

            tileEntityData.load();

            if (tileEntityData.tags == null) return;

            for (Tag tag : tileEntityData.tags) {
                if (tag instanceof CompoundTag) {
                    CompoundTag compoundTag = (CompoundTag) tag;
                    String name = ((StringTag) compoundTag.getChildTagByKey("id")).getValue();
                    TileEntity te = TileEntity.getTileEntity(name);
                    if (te != null && te.getBitmap() != null) {
                        int eX = ((IntTag) compoundTag.getChildTagByKey("x")).getValue();
                        int eY = ((IntTag) compoundTag.getChildTagByKey("y")).getValue();
                        int eZ = ((IntTag) compoundTag.getChildTagByKey("z")).getValue();

                        this.publishProgress(new AbstractMarker(Math.round(eX), Math.round(eY), Math.round(eZ), dimension, te, false));
                    }
                }
            }

        } catch (Exception e) {
            Log.d(this, e);
        }
    }

    private void loadCustomMarkers(int chunkX, int chunkZ) {
        WorldActivityInterface wai = worldProvider.get();
        Collection<AbstractMarker> chunk = wai.getWorld().getMarkerManager()
                .getMarkersOfChunk(chunkX, chunkZ);
        AbstractMarker[] markers = new AbstractMarker[chunk.size()];
        this.publishProgress(chunk.toArray(markers));
    }

    @Override
    protected void onProgressUpdate(AbstractMarker... values) {
        WorldActivityInterface wai = worldProvider.get();

        // Some of the marks may have been added to screen already, remove first.
        // TODO: Why not just skipping them?
        for (AbstractMarker marker : values) {
            // 2019/2/27 fixing crash here.
            // Fatal Exception: java.lang.IllegalStateException
            // The specified child already has a parent.
            // You must call removeView() on the child's parent first.
            // com.qozix.tileview.markers.MarkerLayout.addMarker
            // We found it caused by custom markers reusing issue.
            // Entity and TileEntity marks are all newly created.
            // So we're removing custom marks from parent if present.

            if (marker.view != null) {
                ViewParent par = marker.view.getParent();
                if (par instanceof ViewGroup)
                    ((ViewGroup) par).removeView(marker.view);
            }

            wai.addMarker(marker);
        }
    }


}
