
package com.goavega.cronparser;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CronParserTest {

    private final CronParser cronParser = new CronParser();

    @Test
    void testCompleteCronExpression() {

        String expression = "*/15 0 1,15 * 1-5 /usr/bin/find";

        String result = cronParser.parse(expression);

        assertTrue(result.contains("minute        0 15 30 45"));
        assertTrue(result.contains("hour          0"));
        assertTrue(result.contains("day of month  1 15"));
        assertTrue(result.contains("month         1 2 3 4 5 6 7 8 9 10 11 12"));
        assertTrue(result.contains("day of week   1 2 3 4 5"));
        assertTrue(result.contains("command       /usr/bin/find"));
    }

    @Test
    void testCommandWithSpaces() {

        String expression = "0 0 * * * /usr/bin/find /home/user";

        String result = cronParser.parse(expression);

        assertTrue(result.contains("command       /usr/bin/find /home/user"));
    }

    @Test
    void testMissingTimeFields() {

        String expression = "0 0 * /usr/bin/find";

        assertThrows(IllegalArgumentException.class,
                () -> cronParser.parse(expression));
    }

    @Test
    void testMissingCommand() {

        String expression = "0 0 * * *";

        assertThrows(IllegalArgumentException.class,
                () -> cronParser.parse(expression));
    }

    @Test
    void testEmptyCommand() {

        String expression = "0 0 * * * ";

        assertThrows(IllegalArgumentException.class,
                () -> cronParser.parse(expression));
    }

    @Test
    void testInvalidMinuteValue() {

        String expression = "60 0 * * * /usr/bin/find";

        assertThrows(IllegalArgumentException.class,
                () -> cronParser.parse(expression));
    }

    @Test
    void testInvalidHourValue() {

        String expression = "0 24 * * * /usr/bin/find";

        assertThrows(IllegalArgumentException.class,
                () -> cronParser.parse(expression));
    }

    @Test
    void testInvalidMonthValue() {

        String expression = "0 0 * 13 * /usr/bin/find";

        assertThrows(IllegalArgumentException.class,
                () -> cronParser.parse(expression));
    }
}
