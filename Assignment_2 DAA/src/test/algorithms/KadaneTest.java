package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class KadaneTest {

    @Test
    public void testEmptyArray() {
        Kadane.Result r = Kadane.findMaxSubarray(new int[]{}, new PerformanceTracker());
        assertEquals(0, r.maxSum);
        assertEquals(-1, r.start);
        assertEquals(-1, r.end);
    }

    @Test
    public void testSingleElement() {
        Kadane.Result r = Kadane.findMaxSubarray(new int[]{5}, new PerformanceTracker());
        assertEquals(5, r.maxSum);
        assertEquals(0, r.start);
        assertEquals(0, r.end);
    }

    @Test
    public void testAllNegative() {
        Kadane.Result r = Kadane.findMaxSubarray(new int[]{-3, -5, -2}, new PerformanceTracker());
        assertEquals(-2, r.maxSum);
        assertEquals(2, r.start);
        assertEquals(2, r.end);
    }

    @Test
    public void testMixed() {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        Kadane.Result r = Kadane.findMaxSubarray(arr, new PerformanceTracker());
        assertEquals(6, r.maxSum);
        assertEquals(3, r.start);
        assertEquals(6, r.end);
    }
}