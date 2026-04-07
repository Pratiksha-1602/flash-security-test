package com.example.vulnerable.service;

import java.io.*;

/**
 * Service with command injection vulnerabilities.
 */
public class CommandService {

    // CWE-78: OS Command Injection
    public String executeSystemCommand(String userInput) throws IOException {
        Runtime runtime = Runtime.getRuntime();
        Process process = runtime.exec("sh -c " + userInput);
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }
        return output.toString();
    }

    // CWE-78: Command Injection via ProcessBuilder
    public String pingHost(String hostname) throws IOException {
        ProcessBuilder pb = new ProcessBuilder("sh", "-c", "ping -c 4 " + hostname);
        Process process = pb.start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }
        return output.toString();
    }

    // CWE-78: Command Injection in DNS lookup
    public String dnsLookup(String domain) throws IOException {
        String[] cmd = {"/bin/sh", "-c", "nslookup " + domain};
        Process process = Runtime.getRuntime().exec(cmd);
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }
        return output.toString();
    }

    // CWE-94: Code Injection via ScriptEngine
    public Object evaluateExpression(String expression) throws Exception {
        javax.script.ScriptEngineManager manager = new javax.script.ScriptEngineManager();
        javax.script.ScriptEngine engine = manager.getEngineByName("JavaScript");
        return engine.eval(expression);
    }

    // CWE-95: Dynamic class loading
    public Object loadAndExecute(String className) throws Exception {
        Class<?> clazz = Class.forName(className);
        return clazz.getDeclaredConstructor().newInstance();
    }
}
