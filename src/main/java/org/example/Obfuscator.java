package org.example;

public class Obfuscator {

    private static final String source =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static final String target =
            "Q5A8ZWS0XEDC6RFVT9GBY4HNU3J2MI1KO7LP";

    public static String obfuscate(String s) {

        String upper = s.toUpperCase();

        char[] result = new char[upper.length()];

        for (int i = 0; i < upper.length(); i++) {

            char c = upper.charAt(i);

            int index = source.indexOf(c);

            if (index >= 0) {
                result[i] = target.charAt(index);
            } else {
                result[i] = c;
            }
        }

        return new String(result);
    }

    public static String unobfuscate(String s) {

        char[] result = new char[s.length()];

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            int index = target.indexOf(c);

            if (index >= 0) {
                result[i] = source.charAt(index);
            } else {
                result[i] = c;
            }
        }

        return new String(result);
    }
}