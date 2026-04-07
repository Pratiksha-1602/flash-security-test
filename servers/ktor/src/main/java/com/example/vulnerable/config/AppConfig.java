package com.example.vulnerable.config;

/**
 * Application configuration with hardcoded secrets and sensitive data exposure.
 */
public class AppConfig {

    // CWE-798: Hardcoded Credentials
    public static final String DB_HOST = "prod-db.company.internal";
    public static final String DB_PORT = "3306";
    public static final String DB_NAME = "production_db";
    public static final String DB_USERNAME = "admin";
    public static final String DB_PASSWORD = "P@ssw0rd!2024";

    // CWE-798: Hardcoded API Keys and Tokens
    public static final String AWS_ACCESS_KEY = "AKIAIOSFODNN7EXAMPLE";
    public static final String AWS_SECRET_KEY = "wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY";
    public static final String STRIPE_SECRET_KEY = "sk_live_4eC39HqLyjWDarjtT1zdp7dc";
    public static final String GITHUB_TOKEN = "ghp_ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefgh";
    public static final String SLACK_WEBHOOK_URL = "https://hooks.slack.com/services/T00000000/B00000000/XXXXXXXXXXXXXXXXXXXXXXXX";
    public static final String JWT_SECRET = "my-super-secret-jwt-key-that-should-not-be-here";
    public static final String SENDGRID_API_KEY = "SG.xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx";

    // CWE-798: Hardcoded Private Key
    public static final String PRIVATE_KEY = "-----BEGIN RSA PRIVATE KEY-----\n"
            + "MIIEowIBAAKCAQEA0Z3VS5JJcds3xfn/ygWyF8PbnGy0AHB7MhgHcTz6sE2I2yPB\n"
            + "aNPLKDMOFOyMBP0KTGBSR2JqLUfCkBULHJMBIPMaAr8jVODPSjJAwsIc3PCL+4MF\n"
            + "-----END RSA PRIVATE KEY-----";

    // CWE-312: Cleartext connection strings with embedded credentials
    public static final String MONGO_URI = "mongodb://admin:password123@mongo.prod.internal:27017/myapp";
    public static final String REDIS_URL = "redis://:secretpassword@redis.prod.internal:6379/0";
    public static final String AMQP_URL = "amqp://user:pass123@rabbitmq.prod.internal:5672/vhost";

    // CWE-200: Exposure of Sensitive Information
    public String getDebugInfo() {
        return String.format(
                "DB: %s@%s:%s/%s, AWS: %s, Stripe: %s",
                DB_USERNAME, DB_HOST, DB_PORT, DB_NAME,
                AWS_ACCESS_KEY, STRIPE_SECRET_KEY
        );
    }
}
