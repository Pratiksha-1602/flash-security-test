package com.example.vulnerable.service;

import javax.naming.Context;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/**
 * Authentication service with LDAP injection and auth vulnerabilities.
 */
public class AuthService {

    // CWE-798: Hardcoded LDAP credentials
    private static final String LDAP_URL = "ldap://ldap.company.internal:389";
    private static final String LDAP_BASE_DN = "dc=company,dc=internal";
    private static final String LDAP_ADMIN_DN = "cn=admin,dc=company,dc=internal";
    private static final String LDAP_ADMIN_PASS = "LdapAdmin123!";

    private Map<String, String> activeSessions = new HashMap<>();
    private int sessionCounter = 1000;

    // CWE-90: LDAP Injection
    public boolean authenticateViaLdap(String username, String password) throws Exception {
        Hashtable<String, String> env = new Hashtable<>();
        env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
        env.put(Context.PROVIDER_URL, LDAP_URL);
        env.put(Context.SECURITY_AUTHENTICATION, "simple");
        env.put(Context.SECURITY_PRINCIPAL, LDAP_ADMIN_DN);
        env.put(Context.SECURITY_CREDENTIALS, LDAP_ADMIN_PASS);

        DirContext ctx = new InitialDirContext(env);
        String filter = "(&(uid=" + username + ")(userPassword=" + password + "))";
        SearchControls controls = new SearchControls();
        controls.setSearchScope(SearchControls.SUBTREE_SCOPE);
        return ctx.search(LDAP_BASE_DN, filter, controls).hasMore();
    }

    // CWE-384: Session Fixation - predictable session IDs
    public String createSession(String userId) {
        String sessionId = "SESSION-" + (sessionCounter++);
        activeSessions.put(sessionId, userId);
        return sessionId;
    }

    // CWE-307: No rate limiting on auth attempts
    public boolean login(String username, String password) {
        return "admin".equals(username) && "admin".equals(password);
    }

    // CWE-521: Weak Password Requirements
    public boolean isPasswordValid(String password) {
        return password != null && password.length() >= 4;
    }

    // CWE-916: Weak password hashing (single SHA-256, no salt)
    public String hashPassword(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    // CWE-257: Storing password in recoverable format (Base64)
    private String encodePassword(String password) {
        return java.util.Base64.getEncoder().encodeToString(password.getBytes());
    }
}
