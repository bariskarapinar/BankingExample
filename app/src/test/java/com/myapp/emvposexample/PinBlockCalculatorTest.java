package com.myapp.emvposexample;

import com.myapp.emvposexample.utils.PinBlockCalculator;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Educational Unit Test Suite: ISO 9564-1 Financial PIN Block Calculator Tests.
 *
 * <p>Verifies ISO 9564-1 Format 0 (ISO-0) bitwise XOR math and Format 1 random padding PIN block calculations.</p>
 *
 * @author Financial Security Test Group
 */
public class PinBlockCalculatorTest {

    /**
     * Verifies ISO 9564-1 Format 0 (ISO-0 / ANSI X9.8) PIN block calculation.
     * Clear PIN Field (041234FFFFFFFFFF) XOR PAN Field (0000312345678901) = PIN Block Output.
     */
    @Test
    public void testIso0PinBlockCalculation() {
        String pin = "1234";
        String pan = "4543123456789012";

        // Step 1: Calculate ISO-0 PIN block
        PinBlockCalculator.PinBlockResult result = PinBlockCalculator.calculateIso0(pin, pan);

        // Step 2: Verify intermediate clear PIN and PAN hex fields
        assertNotNull(result);
        assertEquals("041234FFFFFFFFFF", result.clearPinFieldHex);
        assertEquals("0000312345678901", result.panFieldHex);

        // Step 3: Verify bitwise XOR 8-byte PIN block result
        assertEquals("041205DCBA9876FE", result.pinBlockHex);
        assertNotNull(result.explanation);
    }

    /**
     * Verifies ISO 9564-1 Format 1 PIN block calculation (header 0x14 + PIN digits + random padding).
     */
    @Test
    public void testIso1PinBlockCalculation() {
        String pin = "1234";
        // Step 1: Calculate ISO-1 PIN block
        PinBlockCalculator.PinBlockResult result = PinBlockCalculator.calculateIso1(pin);

        // Step 2: Verify 16-character (8-byte) Format 1 output
        assertNotNull(result);
        assertTrue(result.pinBlockHex.startsWith("141234"));
        assertEquals(16, result.pinBlockHex.length());
    }
}
