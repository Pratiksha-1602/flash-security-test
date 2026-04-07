package com.example.vulnerable.model;

import java.io.Serializable;

/**
 * User model with sensitive data exposure issues.
 */
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String username;
    private String password;         // CWE-312: Plaintext password storage
    private String email;
    private String ssn;              // CWE-312: Plaintext SSN
    private String creditCardNumber; // CWE-312: Plaintext credit card

    public User() {}

    public User(int id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // CWE-200: Sensitive info in toString()
    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username + "', password='" + password
                + "', email='" + email + "', ssn='" + ssn
                + "', creditCard='" + creditCardNumber + "'}";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }
    public String getCreditCardNumber() { return creditCardNumber; }
    public void setCreditCardNumber(String creditCardNumber) { this.creditCardNumber = creditCardNumber; }
}
