package com.myapp.emvposexample.utils;

import java.util.Locale;

/**
 * Educational Utility Class: Hexadecimal &amp; Binary Cryptographic Data Converter.
 *
 * <p>In EMV smart card and ISO 8583 payment messaging protocols, all low-level communication
 * is transmitted as raw byte streams. This class provides essential utilities to parse, format,
 * convert, and display hexadecimal payloads, ASCII string fields, and binary bitmasks.</p>
 *
 * <h3>Key Financial Protocol Usages:</h3>
 * <ul>
 *   <li><b>BER-TLV Parsing:</b> Converts raw hexadecimal Tag-Length-Value strings into byte arrays.</li>
 *   <li><b>APDU Command Construction:</b> Converts CLA, INS, P1, P2 hex bytes into binary smart card payloads.</li>
 *   <li><b>ISO 8583 Field Packing:</b> Formats ASCII, BCD, and Binary data elements.</li>
 *   <li><b>Cryptographic Bitmask Inspection:</b> Expands 40-bit TVR (Tag 95) and 16-bit AIP (Tag 82) into binary bit strings.</li>
 * </ul>
 *
 * @author Financial Protocol Engineering Group
 */
public class HexUtils {

    // Upper-case hexadecimal lookup array for fast bitwise nibble conversion
    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

    /**
     * Converts a full byte array into a upper-case hexadecimal string.
     *
     * @param bytes Raw input byte array.
     * @return Formatted upper-case hex string (e.g. "9F2608A1B2C3D4E5").
     */
    public static String bytesToHex(byte[] bytes) {
        if (bytes == null) return "";
        return bytesToHex(bytes, 0, bytes.length);
    }

    /**
     * Converts a slice of a byte array into a upper-case hexadecimal string using bitwise shift operations.
     *
     * @param bytes  Raw input byte array.
     * @param offset Start index.
     * @param length Number of bytes to convert.
     * @return Formatted upper-case hex string.
     */
    public static String bytesToHex(byte[] bytes, int offset, int length) {
        if (bytes == null || length <= 0 || offset < 0 || offset + length > bytes.length) {
            return "";
        }
        char[] hexChars = new char[length * 2];
        for (int j = 0; j < length; j++) {
            int v = bytes[offset + j] & 0xFF; // Unsign byte into integer
            hexChars[j * 2] = HEX_ARRAY[v >>> 4]; // High nibble (upper 4 bits)
            hexChars[j * 2 + 1] = HEX_ARRAY[v & 0x0F]; // Low nibble (lower 4 bits)
        }
        return new String(hexChars);
    }

    /**
     * Parses a hexadecimal string representation into a raw byte array.
     * Non-hex characters are stripped, and odd-length strings are auto-padded with a leading zero.
     *
     * @param hexString Input hex string.
     * @return Parsed byte array.
     */
    public static byte[] hexToBytes(String hexString) {
        if (hexString == null) return new byte[0];
        // Clean non-hexadecimal characters
        String cleaned = hexString.replaceAll("[^0-9A-Fa-f]", "");
        // Prepend leading zero if odd-length hex string
        if (cleaned.length() % 2 != 0) {
            cleaned = "0" + cleaned;
        }
        int len = cleaned.length();
        byte[] data = new byte[len / 2];
        // Convert high and low hex character nibbles into raw bytes
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(cleaned.charAt(i), 16) << 4)
                    + Character.digit(cleaned.charAt(i + 1), 16));
        }
        return data;
    }

    /**
     * Formats a byte array into a traditional terminal 16-column Hex Dump with ASCII preview.
     *
     * @param bytes Raw byte payload.
     * @return Formatted multi-line hex dump string.
     */
    public static String formatHexDump(byte[] bytes) {
        if (bytes == null || bytes.length == 0) return "";
        StringBuilder sb = new StringBuilder();
        int rows = (bytes.length + 15) / 16;
        for (int r = 0; r < rows; r++) {
            // Row offset header
            sb.append(String.format(Locale.US, "%04X  ", r * 16));
            int start = r * 16;
            int count = Math.min(16, bytes.length - start);
            // 16 Hex bytes
            for (int i = 0; i < 16; i++) {
                if (i < count) {
                    int v = bytes[start + i] & 0xFF;
                    sb.append(String.format(Locale.US, "%02X ", v));
                } else {
                    sb.append("   ");
                }
                if (i == 7) sb.append(" ");
            }
            sb.append(" |");
            // ASCII preview
            for (int i = 0; i < count; i++) {
                char c = (char) (bytes[start + i] & 0xFF);
                if (c >= 32 && c <= 126) {
                    sb.append(c);
                } else {
                    sb.append('.');
                }
            }
            sb.append("|\n");
        }
        return sb.toString();
    }

    /**
     * Converts a single byte into an 8-bit binary string representation (e.g. "10000000").
     *
     * @param b Input byte.
     * @return 8-character binary bitmask string.
     */
    public static String byteToBinaryString(byte b) {
        return String.format(Locale.US, "%8s", Integer.toBinaryString(b & 0xFF)).replace(' ', '0');
    }

    /**
     * Converts a byte array into space-separated 8-bit binary strings.
     *
     * @param bytes Input byte array.
     * @return Space-delimited binary bitmask string.
     */
    public static String bytesToBinaryString(byte[] bytes) {
        if (bytes == null) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(byteToBinaryString(bytes[i]));
        }
        return sb.toString();
    }

    /**
     * Converts plain ASCII text into a hexadecimal string representation.
     *
     * @param ascii ASCII string (e.g. "12PAY.SYS.DDF01").
     * @return Hex representation (e.g. "3132504159...").
     */
    public static String asciiToHex(String ascii) {
        if (ascii == null) return "";
        return bytesToHex(ascii.getBytes());
    }

    /**
     * Converts a hexadecimal payload into readable ASCII characters, replacing non-printable bytes with '.'.
     *
     * @param hex Input hex string.
     * @return Human-readable ASCII string representation.
     */
    public static String hexToAscii(String hex) {
        byte[] bytes = hexToBytes(hex);
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            char c = (char) (b & 0xFF);
            if (c >= 32 && c <= 126) {
                sb.append(c);
            } else {
                sb.append('.');
            }
        }
        return sb.toString();
    }
}
