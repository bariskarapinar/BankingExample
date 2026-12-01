package com.myapp.emvposexample.emv;

import com.myapp.emvposexample.utils.HexUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Educational Data Transfer Object: Parsed BER-TLV Data Object Node.
 *
 * <p>Represents an individual Tag-Length-Value (TLV) element in a parsed BER-TLV tree structure.
 * Supports tree nesting for constructed tags (e.g. FCI Template 0x6F, Directory Entry 0x61).</p>
 *
 * @author EMV L2 Kernel Engineering Group
 */
public class TlvElement {

    private final String tagHex;
    private final EmvTag emvTag;
    private final int length;
    private final byte[] valueBytes;
    private final List<TlvElement> children = new ArrayList<>();
    private String explanation = "";

    /**
     * Initializes a parsed BER-TLV node.
     *
     * @param tagHex     Upper-case tag hexadecimal string (e.g. "9F26", "95").
     * @param valueBytes Raw value byte array payload.
     */
    public TlvElement(String tagHex, byte[] valueBytes) {
        this.tagHex = tagHex.toUpperCase();
        this.emvTag = EmvTagDictionary.getTag(this.tagHex);
        this.valueBytes = valueBytes != null ? valueBytes : new byte[0];
        this.length = this.valueBytes.length;
    }

    /**
     * Returns the upper-case hexadecimal tag code.
     */
    public String getTagHex() {
        return tagHex;
    }

    /**
     * Returns the associated dictionary specification metadata.
     */
    public EmvTag getEmvTag() {
        return emvTag;
    }

    /**
     * Returns the value payload length in bytes.
     */
    public int getLength() {
        return length;
    }

    /**
     * Returns raw value payload byte array.
     */
    public byte[] getValueBytes() {
        return valueBytes;
    }

    /**
     * Returns formatted upper-case hexadecimal representation of value payload.
     */
    public String getValueHex() {
        return HexUtils.bytesToHex(valueBytes);
    }

    /**
     * Returns readable ASCII representation of value payload, replacing non-printable bytes with '.'.
     */
    public String getValueAscii() {
        return HexUtils.hexToAscii(getValueHex());
    }

    /**
     * Returns nested child TLV elements if this tag is constructed.
     */
    public List<TlvElement> getChildren() {
        return children;
    }

    /**
     * Adds a nested child TLV element to this node.
     */
    public void addChild(TlvElement child) {
        if (child != null) {
            children.add(child);
        }
    }

    /**
     * Returns whether this node is a constructed tag containing nested child nodes.
     */
    public boolean isConstructed() {
        return emvTag.isConstructed() || !children.isEmpty();
    }

    /**
     * Returns step-by-step technical explanation string (e.g. TVR/AIP bitmask breakdown).
     */
    public String getExplanation() {
        return explanation;
    }

    /**
     * Sets step-by-step technical explanation string.
     */
    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    /**
     * Recursively searches child nodes to find a specific tag by hex identifier.
     *
     * @param tagHex Target tag hex string.
     * @return Matching {@link TlvElement} child node, or null if not found.
     */
    public TlvElement findChildByTag(String tagHex) {
        if (tagHex == null) return null;
        for (TlvElement child : children) {
            if (child.getTagHex().equalsIgnoreCase(tagHex)) {
                return child;
            }
            TlvElement found = child.findChildByTag(tagHex);
            if (found != null) return found;
        }
        return null;
    }
}
