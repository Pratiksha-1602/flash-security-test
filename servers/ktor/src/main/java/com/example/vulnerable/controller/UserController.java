package com.example.vulnerable.controller;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;

/**
 * Controller with XSS, SSRF, and other web vulnerabilities.
 */
public class UserController {

    // CWE-79: Reflected Cross-Site Scripting (XSS)
    public String handleSearch(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String query = request.getParameter("q");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Search Results for: " + query + "</h1>");
        out.println("</body></html>");
        return query;
    }

    // CWE-79: Stored XSS via user profile
    public String displayUserProfile(String username, String bio) {
        return "<div class='profile'>"
                + "<h2>" + username + "</h2>"
                + "<p>" + bio + "</p>"
                + "</div>";
    }

    // CWE-918: Server-Side Request Forgery (SSRF)
    public String fetchUrl(HttpServletRequest request) throws IOException {
        String url = request.getParameter("url");
        java.net.URL targetUrl = new java.net.URL(url);
        BufferedReader reader = new BufferedReader(new InputStreamReader(targetUrl.openStream()));
        StringBuilder content = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            content.append(line);
        }
        reader.close();
        return content.toString();
    }

    // CWE-614/CWE-1004: Insecure Cookie (missing Secure and HttpOnly)
    public void setSessionCookie(HttpServletResponse response, String sessionId) {
        Cookie cookie = new Cookie("SESSIONID", sessionId);
        cookie.setPath("/");
        cookie.setMaxAge(86400);
        response.addCookie(cookie);
    }

    // CWE-601: Open Redirect
    public void handleRedirect(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String redirectUrl = request.getParameter("redirect");
        response.sendRedirect(redirectUrl);
    }

    // CWE-113: HTTP Response Splitting
    public void setCustomHeader(HttpServletRequest request, HttpServletResponse response) {
        String headerValue = request.getParameter("lang");
        response.setHeader("Content-Language", headerValue);
    }
}
