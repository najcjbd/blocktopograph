package com.mithrilmania.blocktopograph.nbt;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import com.mithrilmania.blocktopograph.nbt.convert.DataConverter;
import com.mithrilmania.blocktopograph.nbt.convert.NBTConstants;
import com.mithrilmania.blocktopograph.nbt.tags.ByteTag;
import com.mithrilmania.blocktopograph.nbt.tags.CompoundTag;
import com.mithrilmania.blocktopograph.nbt.tags.ListTag;
import com.mithrilmania.blocktopograph.nbt.tags.StringTag;
import com.mithrilmania.blocktopograph.nbt.tags.Tag;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NBTFormatTest {

    @Test
    public void emptyListPreservesElementType() throws Exception {
        ArrayList<Tag> rootTags = new ArrayList<>();
        rootTags.add(new ByteTag("flag", (byte) 1));
        ListTag list = new ListTag("ench", new ArrayList<>());
        list.setElementType(NBTConstants.NBTType.BYTE.id);
        rootTags.add(list);
        CompoundTag root = new CompoundTag("", rootTags);
        byte[] out = DataConverter.write(Collections.singletonList(root));

        int pos = 3; // root compound header: type + empty name
        pos += 1 + 2 + 4 + 1; // Byte tag "flag"
        assertEquals(9, out[pos] & 0xff); // List tag type
        pos += 1 + 2 + 4; // list header: type, name len, "ench"
        assertEquals(NBTConstants.NBTType.BYTE.id, out[pos] & 0xff);

        List<Tag> parsed = DataConverter.read(out);
        ListTag parsedList = (ListTag) ((CompoundTag) parsed.get(0)).getChildTagByKey("ench");
        assertEquals(NBTConstants.NBTType.BYTE.id, parsedList.getElementType());
        assertArrayEquals(out, DataConverter.write(parsed));
    }

    @Test
    public void scriptDataIntLengthAndBinaryPayloadRoundTrip() throws Exception {
        byte[] binary = new byte[]{(byte) 0x85, (byte) 0xc4, 0x1f, 'a', 'b', 'c', (byte) 0xff};
        StringTag script = new StringTag("scriptData", new String(binary, NBTConstants.CHARSET), true, binary);
        CompoundTag root = new CompoundTag("", new ArrayList<>(Collections.singletonList(script)));
        byte[] out = DataConverter.write(Collections.singletonList(root));
        int lenPos = 3 + 1 + 2 + 10;
        assertEquals(binary.length, out[lenPos] & 0xff);
        assertEquals(0, out[lenPos + 1]);

        List<Tag> parsed = DataConverter.read(out);
        StringTag parsedTag = (StringTag) ((CompoundTag) parsed.get(0)).getChildTagByKey("scriptData");
        assertTrue(parsedTag.isIntLength());
        assertArrayEquals(binary, parsedTag.getRawValue());
        assertArrayEquals(out, DataConverter.write(parsed));
    }

    @Test
    public void realNetease118PlayerRoundTrip() throws Exception {
        InputStream in = NBTFormatTest.class.getResourceAsStream("/player_1_18_netease.bin");
        assertNotNull(in);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = in.read(buf)) > 0) baos.write(buf, 0, n);
        in.close();
        byte[] data = baos.toByteArray();
        List<Tag> tags = DataConverter.read(data);
        assertEquals(1, tags.size());
        CompoundTag player = (CompoundTag) tags.get(0);
        assertNotNull(player.getChildTagByKey("scriptData"));
        assertTrue(player.getChildTagByKey("Pos") instanceof ListTag);
        assertEquals(NBTConstants.NBTType.INT.id, player.getChildTagByKey("DimensionId").getType().id);
        assertArrayEquals(data, DataConverter.write(tags));
    }
}
