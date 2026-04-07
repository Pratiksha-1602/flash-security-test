package com.example.vulnerable.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.yaml.snakeyaml.Yaml;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.*;

/**
 * Service with deserialization and XML parsing vulnerabilities.
 */
public class DeserializationService {

    // CWE-502: Deserialization of Untrusted Data
    public Object deserializeObject(byte[] data) throws IOException, ClassNotFoundException {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        ObjectInputStream ois = new ObjectInputStream(bis);
        return ois.readObject();
    }

    // CWE-502: Unsafe deserialization from file
    public Object deserializeFromFile(String filePath) throws IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream(filePath);
        ObjectInputStream ois = new ObjectInputStream(fis);
        Object obj = ois.readObject();
        ois.close();
        return obj;
    }

    // CWE-611: XML External Entity (XXE) Injection
    public org.w3c.dom.Document parseXml(String xmlContent) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.parse(new ByteArrayInputStream(xmlContent.getBytes()));
    }

    // CWE-611: XXE via SAX Parser
    public void parseSaxXml(InputStream xmlInput) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser parser = factory.newSAXParser();
        parser.parse(xmlInput, new org.xml.sax.helpers.DefaultHandler());
    }

    // CWE-502: Unsafe YAML deserialization
    public Object parseYaml(String yamlContent) {
        Yaml yaml = new Yaml();
        return yaml.load(yamlContent);
    }

    // CWE-502: Unsafe JSON with Jackson polymorphic typing
    public Object parseJsonWithType(String json) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.enableDefaultTyping();
        return mapper.readValue(json, Object.class);
    }

    // CWE-776: XML Entity Expansion (Billion Laughs)
    public org.w3c.dom.Document parseXmlNoLimits(InputStream xmlInput) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.parse(xmlInput);
    }
}
