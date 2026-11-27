
package com.goavega.cronparser;

import java.util.List;

public class CronParser {

    public String parse(String cronExpression) {

        String[] fields = cronExpression.trim().split("\\s+", 6);

        if (fields.length != 6) {
            throw new IllegalArgumentException(
                    "Cron expression must contain five time fields and a command."
            );
        }

        if (fields[5].trim().isEmpty()) {
            throw new IllegalArgumentException("Command cannot be empty.");
        }

        List<Integer> minutes =
                CronFieldParser.expand(fields[0], 0, 59);

        List<Integer> hours =
                CronFieldParser.expand(fields[1], 0, 23);

        List<Integer> daysOfMonth =
                CronFieldParser.expand(fields[2], 1, 31);

        List<Integer> months =
                CronFieldParser.expand(fields[3], 1, 12);

        List<Integer> daysOfWeek =
                CronFieldParser.expand(fields[4], 0, 7);

        StringBuilder output = new StringBuilder();

        output.append(format("minute", minutes));
        output.append(format("hour", hours));
        output.append(format("day of month", daysOfMonth));
        output.append(format("month", months));
        output.append(format("day of week", daysOfWeek));
        output.append(String.format("%-14s%s%n", "command", fields[5]));

        return output.toString();
    }

    private String format(String fieldName, List<Integer> values) {

        StringBuilder valueString = new StringBuilder();

        for (int value : values) {

            if (valueString.length() > 0) {
                valueString.append(" ");
            }

            valueString.append(value);
        }

        return String.format("%-14s%s%n", fieldName, valueString);
    }
}
