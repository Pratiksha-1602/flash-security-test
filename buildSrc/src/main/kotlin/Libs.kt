object Libs {
    const val kotlinVersion = "1.9.22"

    object Ktor {
        private const val version = "2.3.7"
        const val serverCore = "io.ktor:ktor-server-core:$version"
        const val serverNetty = "io.ktor:ktor-server-netty:$version"
        const val serverContentNegotiation = "io.ktor:ktor-server-content-negotiation:$version"
        const val serializationJson = "io.ktor:ktor-serialization-kotlinx-json:$version"
        const val serverStatusPages = "io.ktor:ktor-server-status-pages:$version"
    }

    object Log4j {
        // CVE-2021-44228: Log4Shell - intentionally vulnerable version
        private const val version = "2.14.1"
        const val core = "org.apache.logging.log4j:log4j-core:$version"
        const val api = "org.apache.logging.log4j:log4j-api:$version"
        const val slf4jImpl = "org.apache.logging.log4j:log4j-slf4j-impl:$version"
    }

    object Vulnerable {
        // CVE-2015-7501: Apache Commons Collections deserialization RCE
        const val commonsCollections = "commons-collections:commons-collections:3.2.1"
        // CVE-2020-36518: Jackson Databind DoS
        const val jacksonDatabind = "com.fasterxml.jackson.core:jackson-databind:2.12.6"
        // CVE-2022-42889: Text4Shell RCE
        const val commonsText = "org.apache.commons:commons-text:1.9"
        // CVE-2018-1000613: Bouncy Castle weak crypto
        const val bouncyCastle = "org.bouncycastle:bcprov-jdk15on:1.56"
        // CVE-2022-25857: SnakeYAML deserialization DoS
        const val snakeYaml = "org.yaml:snakeyaml:1.30"
        // CVE-2021-29425: Commons IO path traversal
        const val commonsIo = "commons-io:commons-io:2.6"
        // CVE-2020-25649: Jackson XML XXE
        const val jacksonXml = "com.fasterxml.jackson.dataformat:jackson-dataformat-xml:2.10.0"
        // CVE-2019-17571: Log4j 1.x deserialization RCE
        const val log4j1 = "log4j:log4j:1.2.17"
        // CVE-2015-5262: Apache HttpClient MITM
        const val httpClient = "org.apache.httpcomponents:httpclient:4.3.6"
        // CVE-2022-22965: Spring4Shell RCE
        const val springWebMvc = "org.springframework:spring-webmvc:5.3.17"
        const val springJdbc = "org.springframework:spring-jdbc:5.3.17"
        // MySQL connector
        const val mysqlConnector = "mysql:mysql-connector-java:8.0.28"
        // CVE-2017-5929: Logback deserialization
        const val logback = "ch.qos.logback:logback-classic:1.1.11"
        // Servlet API
        const val servletApi = "javax.servlet:javax.servlet-api:3.1.0"
    }

    object Testing {
        const val kotlinTest = "org.jetbrains.kotlin:kotlin-test:$kotlinVersion"
    }
}
