package com.myapp.emvposexample;

import com.myapp.emvposexample.emv.TlvElement;
import com.myapp.emvposexample.emv.TlvParser;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Educational Unit Test Suite: BER-TLV Parser Functional Tests.
 *
 * <p>Verifies primitive BER-TLV decoding, constructed FCI template nesting,
 * and TVR 40-bit bitmask explanation generation.</p>
 *
 * @author EMV L2 Kernel Test Group
 */
public class TlvParserTest {

    /**
     * Verifies decoding of primitive TLV payload tags (Tag 9F02 Amount Authorised &amp; Tag 5F2A Currency Code).
     */
    @Test
    public void testParseSimpleTlv() {
        String hex = "9F02060000001000005F2A020792";
        // Step 1: Parse raw BER-TLV hex payload
        List<TlvElement> elements = TlvParser.parseHex(hex);

        // Step 2: Verify parsed element count
        assertEquals(2, elements.size());

        // Step 3: Verify Tag 9F02 Amount Authorised payload attributes
        TlvElement tag9F02 = elements.get(0);
        assertEquals("9F02", tag9F02.getTagHex());
        assertEquals(6, tag9F02.getLength());
        assertEquals("000000100000", tag9F02.getValueHex());

        // Step 4: Verify Tag 5F2A Currency Code payload attributes
        TlvElement tag5F2A = elements.get(1);
        assertEquals("5F2A", tag5F2A.getTagHex());
        assertEquals(2, tag5F2A.getLength());
        assertEquals("0792", tag5F2A.getValueHex());
    }

    /**
     * Verifies recursive tree nesting for constructed templates (Tag 6F FCI Template containing Tag 84 DF Name).
     */
    @Test
    public void testParseConstructedFciTlv() {
        String hex = "6F0B840731325041592E53";
        // Step 1: Parse constructed BER-TLV template
        List<TlvElement> elements = TlvParser.parseHex(hex);

        assertEquals(1, elements.size());

        // Step 2: Verify outer FCI Template node
        TlvElement fci = elements.get(0);
        assertEquals("6F", fci.getTagHex());
        assertTrue(fci.isConstructed());
        assertEquals(1, fci.getChildren().size());

        // Step 3: Verify nested child Tag 84 DF Name node
        TlvElement dfName = fci.getChildren().get(0);
        assertEquals("84", dfName.getTagHex());
        assertEquals("31325041592E53", dfName.getValueHex());
    }

    /**
     * Verifies TVR (Tag 95) 40-bit bitmask technical explanation generation.
     */
    @Test
    public void testTvrExplanation() {
        byte[] tvr = new byte[]{0x00, 0x00, 0x00, (byte) 0x80, 0x00};
        String explanation = TlvParser.explainTVR(tvr);
        assertNotNull(explanation);
        assertTrue(explanation.contains("floor limit"));
    }
}
