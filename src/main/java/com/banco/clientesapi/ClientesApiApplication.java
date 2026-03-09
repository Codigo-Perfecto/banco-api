package com.banco.clientesapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClientesApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientesApiApplication.class, args);
    }

}

/*  ClientesApiApplication.java :

    Este archivo es el corazón del backend.
    Es el punto de arranque de toda la aplicación Spring Boot.

    El paquete com.banco.clientesapi define el paquete raíz del proyecto.
    👉 Esto es importante porque Spring escanea automáticamente todas las clases que estén:
    + en este paquete
    + o en subpaquetes (controller, service, repository, etc.)
    📌 Define el namespace de la clase.

    🔹 SpringApplication : org.springframework.boot.SpringApplication
    Es la clase que:
    + arranca Spring
    + levanta el servidor embebido (Tomcat)
    + inicializa todo el contexto de la aplicación

    🔹 @SpringBootApplication : org.springframework.boot.autoconfigure.SpringBootApplication
    Es la anotación más importante de Spring Boot.
    Esta anotación combina 3 cosas en una sola:
    + @SpringBootConfiguration
    + @EnableAutoConfiguration
    + @ComponentScan

    🔹 @ComponentScan
    Le dice a Spring:
    "Buscá automáticamente clases anotadas con
    @RestController, @Service, @Repository, etc."
    📍 Busca desde com.banco.clientesapi hacia abajo.

    🔹 @EnableAutoConfiguration
    Spring se configura solo según lo que tenga el proyecto.
    Ejemplos:
    Si detecta spring-boot-starter-web → configura Tomcat y MVC
    Si detecta spring-data-jpa → configura JPA y Hibernate
    Si detecta H2 → configura base en memoria
    👉 Por eso no escribimos casi configuración manual.

    🔹 @SpringBootConfiguration
    Marca esta clase como clase de configuración principal.
    🚀 ⃣  Clase principal
    public class ClientesApiApplication

    🔥 ¿Qué hace SpringApplication.run()?
    Cuando se ejecuta:
    ✔️ Crea el contexto de Spring
    ✔️ Configura beans automáticamente ( una instancia de una clase creada y administrada por Spring)
        Ejemplos Tipicos: @RestController, @Service, @Repository, @Component
    ✔️ Levanta Tomcat embebido
    ✔️ Inicializa controladores, servicios, repositorios
    ✔️ Arranca la app en http://localhost:8080

    🧪 ¿Qué pasa cuando ejecutás ./gradlew bootRun o Run en IntelliJ?
    1️⃣  Java entra al main()
    2️⃣  Spring Boot inicializa la aplicación
    3️⃣  Se levanta Tomcat
    4️⃣  Se registran los endpoints (@GetMapping, etc.)
    5️⃣  La API queda lista para recibir requests

    Spring crea un ApplicationContext que actúa como un contenedor de beans, encargado de instanciar, configurar y
    gestionar el ciclo de vida de los componentes de la aplicación, así como de inyectar sus dependencias.


    flujo estándar que usan casi todas las APIs modernas:

    Frontend
       ↓
    POST /auth/login
       ↓
    Spring Security
       ↓
    JWT generado
       ↓
    Frontend guarda token
       ↓
    Cada request envía
    Authorization: Bearer TOKEN
       ↓
    JwtFilter valida token
       ↓
    Endpoint protegido
*/
