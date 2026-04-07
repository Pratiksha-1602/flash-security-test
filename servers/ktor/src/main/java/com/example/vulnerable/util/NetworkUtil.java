package com.example.vulnerable.util;

import javax.net.ssl.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.Socket;
import java.net.URL;
import java.security.cert.X509Certificate;

/**
 * Network utility with SSL/TLS and connection vulnerabilities.
 */
public class NetworkUtil {

    // CWE-295: Improper Certificate Validation - Trust All Certificates
    public static void disableSslVerification() throws Exception {
        TrustManager[] trustAllCerts = new TrustManager[]{
            new X509TrustManager() {
                public X509Certificate[] getAcceptedIssuers() { return null; }
                public void checkClientTrusted(X509Certificate[] certs, String authType) { }
                public void checkServerTrusted(X509Certificate[] certs, String authType) { }
            }
        };

        SSLContext sc = SSLContext.getInstance("SSL");
        sc.init(null, trustAllCerts, new java.security.SecureRandom());
        HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

        HostnameVerifier allHostsValid = (hostname, session) -> true;
        HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
    }

    // CWE-319: Cleartext Transmission of Sensitive Information
    public String sendCredentialsOverHttp(String username, String password) throws IOException {
        URL url = new URL("http://api.example.com/login");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);

        String body = "username=" + username + "&password=" + password;
        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes());
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        return reader.readLine();
    }

    // CWE-757: Weak SSL protocol (SSLv3 - POODLE attack)
    public Socket createWeakSocket(String host, int port) throws Exception {
        SSLContext context = SSLContext.getInstance("SSLv3");
        context.init(null, null, null);
        SSLSocketFactory factory = context.getSocketFactory();
        return factory.createSocket(host, port);
    }

    // CWE-918: SSRF via URL parameter
    public String proxyRequest(String targetUrl) throws IOException {
        URL url = new URL(targetUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        return response.toString();
    }
}
