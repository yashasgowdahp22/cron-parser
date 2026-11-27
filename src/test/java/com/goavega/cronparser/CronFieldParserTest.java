
package com.goavega.cronparser;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

class CronFieldParserTest {

    @Test
    void testWildcard() {

        List<Integer> result = CronFieldParser.expand("*", 0, 5);

        assertEquals(Arrays.asList(0, 1, 2, 3, 4, 5), result);
    }

    @Test
    void testStepValues() {

        List<Integer> result = CronFieldParser.expand("*/15", 0, 59);

        assertEquals(Arrays.asList(0, 15, 30, 45), result);
    }

    @Test
    void testCommaSeparatedValues() {

        List<Integer> result = CronFieldParser.expand("1,15", 1, 31);

        assertEquals(Arrays.asList(1, 15), result);
    }

    @Test
    void testRange() {

        List<Integer> result = CronFieldParser.expand("1-5", 0, 59);

        assertEquals(Arrays.asList(1, 2, 3, 4, 5), result);
    }

    @Test
    void testRangeWithStep() {

        List<Integer> result = CronFieldParser.expand("1-10/2", 0, 59);

        assertEquals(Arrays.asList(1, 3, 5, 7, 9), result);
    }

    @Test
    void testSingleValue() {

        List<Integer> result = CronFieldParser.expand("5", 0, 59);

        assertEquals(Arrays.asList(5), result);
    }

    @Test
    void testDuplicateValuesAreRemoved() {

        List<Integer> result = CronFieldParser.expand("1,3,1,5", 0, 59);

        assertEquals(Arrays.asList(1, 3, 5), result);
    }

    @Test
    void testInvalidValue() {

        assertThrows(IllegalArgumentException.class,
                () -> CronFieldParser.expand("60", 0, 59));
    }

    @Test
    void testInvalidRange() {

        assertThrows(IllegalArgumentException.class,
                () -> CronFieldParser.expand("10-5", 0, 59));
    }

    @Test
    void testZeroStep() {

        assertThrows(IllegalArgumentException.class,
                () -> CronFieldParser.expand("*/0", 0, 59));
    }

    @Test
    void testEmptyExpression() {

        assertThrows(IllegalArgumentException.class,
                () -> CronFieldParser.expand("", 0, 59));
    }

    @Test
    void testSingleValueWithStepIsInvalid() {

        assertThrows(IllegalArgumentException.class,
                () -> CronFieldParser.expand("5/2", 0, 59));
    }

    @Test
    void testVeryLargeStep() {

        List<Integer> result =
                CronFieldParser.expand("*/2147483647", 0, 59);

        assertEquals(Arrays.asList(0), result);
    }
}
