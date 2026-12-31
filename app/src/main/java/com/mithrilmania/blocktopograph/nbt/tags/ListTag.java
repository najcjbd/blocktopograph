package com.mithrilmania.blocktopograph.nbt.tags;

import com.mithrilmania.blocktopograph.nbt.convert.NBTConstants;

import java.util.ArrayList;

public class ListTag extends Tag<ArrayList<Tag>> {


    private static final long serialVersionUID = -4765717626522070446L;

    // Element type of an empty list; needed to round-trip lists whose length is 0.
    private int elementType = -1;

    public ListTag(String name, ArrayList<Tag> value) {
        super(name, value);
    }

    public int getElementType() {
        return elementType;
    }

    public void setElementType(int elementType) {
        this.elementType = elementType;
    }

    @Override
    public NBTConstants.NBTType getType() {
        return NBTConstants.NBTType.LIST;
    }


    public String toString(){
        String name = getName();
        String type = getType().name();
        ArrayList<Tag> value = getValue();
        StringBuilder bldr = new StringBuilder();
        bldr.append(type == null ? "?" : ("TAG_" + type))
                .append(name == null ? "(?)" : ("(" + name + ")"));

        if(value != null) {
            bldr.append(": ")
                .append(value.size())
                .append(" entries\n[\n");
            for (Tag entry : value) {
                //pad each line of the value
                bldr.append("   ")
                    .append(entry.toString().replaceAll("\n", "\n   "))
                    .append("\n");
            }
            bldr.append("]");
        } else bldr.append(":?");

        return bldr.toString();
    }


    @Override
    public ListTag getDeepCopy() {
        ListTag copy;
        if(value != null){
            ArrayList<Tag> listCopy = new ArrayList<>();
            for(Tag tag : value){
                listCopy.add(tag.getDeepCopy());
            }
            copy = new ListTag(name, listCopy);
        } else copy = new ListTag(name, null);
        copy.setElementType(elementType);
        return copy;
    }

}
