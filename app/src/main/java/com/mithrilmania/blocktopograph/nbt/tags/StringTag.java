package com.mithrilmania.blocktopograph.nbt.tags;

import com.mithrilmania.blocktopograph.nbt.convert.NBTConstants;

public class StringTag extends Tag<String> {

    private static final long serialVersionUID = 9167318877259218937L;

    private final boolean intLength;
    // Preserved verbatim when the payload is not valid UTF-8 (e.g. binary scriptData).
    private byte[] rawValue;
    private boolean edited;

    public StringTag(String name, String value) {
        this(name, value, false, null);
    }

    public StringTag(String name, String value, boolean intLength) {
        this(name, value, intLength, null);
    }

    public StringTag(String name, String value, boolean intLength, byte[] rawValue) {
        super(name, value);
        this.intLength = intLength;
        this.rawValue = rawValue;
    }

    public boolean isIntLength() {
        return intLength;
    }

    public byte[] getRawValue() {
        return edited ? null : rawValue;
    }

    @Override
    public void setValue(String value) {
        super.setValue(value);
        edited = true;
        rawValue = null;
    }

    @Override
    public NBTConstants.NBTType getType() {
        return NBTConstants.NBTType.STRING;
    }

    @Override
    public StringTag getDeepCopy() {
        return new StringTag(name, value, intLength, rawValue == null ? null : rawValue.clone());
    }
}
