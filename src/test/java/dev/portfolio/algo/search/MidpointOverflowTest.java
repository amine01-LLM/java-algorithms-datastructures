package dev.portfolio.algo.search;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Demonstrates why BinarySearch computes the midpoint as low + (high - low) / 2. */
class MidpointOverflowTest {

    @Test
    void naiveMidpointOverflowsButSafeMidpointDoesNot() {
        int low = 2_000_000_000;
        int high = 2_100_000_000;

        assertTrue(low + high < 0, "int addition wraps around to a negative number");
        assertEquals(2_050_000_000, low + (high - low) / 2);
    }
}
