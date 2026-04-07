package com.example.vulnerable;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Intentionally vulnerable class for security tool testing.
 */
public class App {

    private static final Logger logger = LogManager.getLogger(App.class);

    // CWE-798: Hardcoded Credentials
    private static final String DB_USERNAME = "admin";
    private static final String DB_PASSWORD = "SuperSecret123!";
    private static final String API_KEY = "AKIAIOSFODNN7EXAMPLE";
    private static final String SECRET_KEY = "wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY";

    public void run(String userInput) {
        // CWE-117: Log Injection - user input directly in log
        logger.info("User provided input: " + userInput);
        System.out.println("DB Connection: " + DB_USERNAME + ":" + DB_PASSWORD);
    }
}
