package com.csc207.group.data_access;

/** Reads API credentials from environment variables so they are never stored in the code. */
final class ApiKeys {
    private ApiKeys() {
    }

    static String get(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            System.err.println("Missing environment variable: " + name + " (see README)");
            return "";
        }
        return value;
    }
}
