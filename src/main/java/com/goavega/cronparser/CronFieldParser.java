
package com.goavega.cronparser;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class CronFieldParser {

    public static List<Integer> expand(String expression, int min, int max) {

        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Invalid empty field.");
        }

        TreeSet<Integer> values = new TreeSet<>();

        String[] parts = expression.split(",", -1);

        for (String part : parts) {

            if (part.isEmpty()) {
                throw new IllegalArgumentException("Invalid empty field.");
            }

            String[] stepParts = part.split("/", -1);

            if (stepParts.length > 2) {
                throw new IllegalArgumentException("Invalid step expression.");
            }

            String base = stepParts[0];

            int step = 1;

            if (stepParts.length == 2) {

                if (stepParts[1].isEmpty()) {
                    throw new IllegalArgumentException("Step value is missing.");
                }

                step = parseNumber(stepParts[1]);

                if (step <= 0) {
                    throw new IllegalArgumentException("Step must be positive.");
                }

                if (!base.equals("*") && !base.contains("-")) {
                    throw new IllegalArgumentException("Invalid step expression.");
                }
            }

            int start;
            int end;

            if (base.equals("*")) {

                start = min;
                end = max;

            } else if (base.contains("-")) {

                String[] range = base.split("-", -1);

                if (range.length != 2) {
                    throw new IllegalArgumentException("Invalid range.");
                }

                start = parseNumber(range[0]);
                end = parseNumber(range[1]);

            } else {

                start = parseNumber(base);
                end = start;
            }

            if (start < min || end > max || start > end) {
                throw new IllegalArgumentException(
                        "Value out of range or invalid range: " + part
                );
            }

            for (int i = start; i <= end; ) {

                values.add(i);

                if (end - i < step) {
                    break;
                }

                i = i + step;
            }
        }

        List<Integer> result = new ArrayList<>(values);

        return result;
    }

    private static int parseNumber(String value) {

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Invalid numeric value: " + value
            );
        }
    }
}
