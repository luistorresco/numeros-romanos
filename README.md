# Mi Aplicación Java

Un proyecto Java simple con Maven.

## Estructura del Proyecto

```
.
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       └── Main.java
│   │   └── resources/
│   └── test/
│       └── java/
│           └── com/example/
├── pom.xml
└── README.md
```

## Requisitos

- Java 11 o superior
- Maven 3.6 o superior

## Compilar el Proyecto

```bash
mvn clean compile
```

## Ejecutar la Aplicación

```bash
mvn exec:java -Dexec.mainClass="com.example.Main"
```

O después de compilar:
```bash
java -cp target/my-java-app-1.0.0.jar com.example.Main
```

## Empaquetar

```bash
mvn clean package
```

Esto creará un JAR ejecutable en `target/my-java-app-1.0.0.jar`
