package org.example;

public class Main {

    public static void main(String[] args) {

        if (args.length != 3) {

            System.out.println("""
                    Using:
                    
                    obfuscate input.xml output.xml
                    unobfuscate input.xml output.xml
                    """);

            return;
        }

        String mode = args[0];
        String input = args[1];
        String output = args[2];

        try {

            switch (mode) {

                case "obfuscate" -> {

                    XmlProcessor.process(
                            input,
                            output,
                            true
                    );

                    System.out.println("File successfully obfuscated.");
                }

                case "unobfuscate" -> {

                    XmlProcessor.process(
                            input,
                            output,
                            false
                    );

                    System.out.println("File successfully restored.");
                }

                default ->
                        System.out.println(
                                "Unknown mode."
                        );
            }

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
}