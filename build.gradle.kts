plugins {
    id("java")
    id("org.liquibase.gradle") version "2.2.0"
    id("application")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

group = "br.com.dio"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.liquibase:liquibase-core:4.29.1")
    implementation("mysql:mysql-connector-java:8.0.33")
    implementation("org.projectlombok:lombok:1.18.34")

    annotationProcessor("org.projectlombok:lombok:1.18.34")

    // Adicionar dependências para testes
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Dependências específicas para o Liquibase runtime
    liquibaseRuntime("org.liquibase:liquibase-core:4.29.1")
    liquibaseRuntime("mysql:mysql-connector-java:8.0.33")
    liquibaseRuntime("info.picocli:picocli:4.6.3")
}

// Configuração do Liquibase
liquibase {
    activities.register("main") {
        this.arguments = mapOf(
            "changelogFile" to "db/changelog/db.changelog-master.yml",
            "url" to "jdbc:mysql://localhost:3307/board",
            "username" to "board",
            "password" to "board",
            "driver" to "com.mysql.cj.jdbc.Driver",
            "searchPath" to "src/main/resources"
        )
    }
    runList = "main"
}

// Configuração da aplicação
application {
    mainClass.set("br.com.dio.Main")
}

tasks.test {
    useJUnitPlatform()
}