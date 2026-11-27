package com.goavega.cronparser;

public class Main {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Usage: java Main \"<cron expression>\"");
            return;
        }

        try {
            CronParser cronParser = new CronParser();

            String result = cronParser.parse(args[0]);

            System.out.print(result);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}