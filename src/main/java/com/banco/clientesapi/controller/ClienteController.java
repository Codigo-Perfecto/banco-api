package com.banco.clientesapi.controller;

import com.banco.clientesapi.cliente.Cliente;
import com.banco.clientesapi.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@CrossOrigin(origins = "http://localhost:4200")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    // 🔹 GET todos
    @GetMapping
    public List<Cliente> obtenerClientes() {
        return service.obtenerTodos();
    }

    // 🔹 GET por id (para editar)
    @GetMapping("/{id}")
    public Cliente obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    // 🔹 POST crear
    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return service.crear(cliente);
    }

    // 🔹 PUT editar
    @PutMapping("/{id}")
    public Cliente editarCliente(
            @PathVariable Long id,
            @RequestBody Cliente cliente
    ) {
        return service.editar(id, cliente);
    }

    // 🔹 DELETE eliminar
    @DeleteMapping("/{id}")
    public void eliminarCliente(@PathVariable Long id) {
        service.eliminar(id);
    }
}

/*
* Todo lo que esté en ClienteController.java tiene una función clara:

🧠 Recibir peticiones HTTP (GET, POST, PUT, DELETE)
🧠 Responder a Angular / Postman


* 📥 Imports
import com.banco.clientesapi.cliente.Cliente;
import com.banco.clientesapi.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

Cliente → el modelo (la clase Cliente)
ClienteService → la lógica de negocio
org.springframework.web.bind.annotation.* → anotaciones REST (@GetMapping, @PostMapping, etc.)
List → porque devolvemos listas de clientes


* @RestController

💡 Esto le dice a Spring:

    “Esta clase es un controlador REST”

Significa:
    Recibe requests HTTP
    Devuelve JSON
    No devuelve vistas HTML

Ejemplo de respuesta:
{
  "id": 1,
  "nombre": "Juan",
  "email": "juan@mail.com",
  "telefono": "1234"
}


* 🛣️ @RequestMapping("/clientes")

@RequestMapping("/clientes")
Esto define la ruta base del controlador.

📌 Todas las URLs empiezan con:
http://localhost:8080/clientes

Ejemplos:

GET /clientes
POST /clientes
GET /clientes/1
DELETE /clientes/5


* 🔓 @CrossOrigin
@CrossOrigin(origins = "http://localhost:4200")

Esto es MUY importante 👀

👉 Permite que Angular (puerto 4200) pueda llamar al backend (8080).

Sin esto:
❌ Error de CORS
❌ Angular no puede consumir la API


* 🧩 Inyección del Service
private final ClienteService service;

El controller NO hace lógica, solo delega.
👉 Todo el trabajo real lo hace ClienteService.


* 🧱 Constructor
public ClienteController(ClienteService service) {
    this.service = service;
}

Esto es inyección de dependencias.

Spring:
Crea un ClienteService
Se lo pasa automáticamente al controller

📌 Ventaja:
Código limpio
Fácil de mantener
Buenas prácticas


* 🚀 ENDPOINTS (uno por uno)

🔹 GET todos los clientes
👉 Se ejecuta solo cuando alguien hace una petición HTTP GET a /clientes
👉 GET Sirve para OBTENER datos. No modifica nada.

Se ejecuta cuando Angular tiene algo como esto:

obtenerClientes(): Observable<Cliente[]> {
  return this.http.get<Cliente[]>('http://localhost:8080/clientes');
}

@GetMapping
public List<Cliente> obtenerClientes() {
    return service.obtenerTodos();
}

📌 Se ejecuta cuando llamás a:
GET http://localhost:8080/clientes

✔ Devuelve:
Una lista de clientes en JSON
✔ Llama al service:
service.obtenerTodos();

🔹 GET cliente por ID
@GetMapping("/{id}")
public Cliente obtenerPorId(@PathVariable Long id) {
    return service.obtenerPorId(id);
}

📌 URL:
GET http://localhost:8080/clientes/1

🔍 ¿Qué hace @PathVariable?
Toma el 1 de la URL
Lo guarda en la variable id

Ejemplo:
/clientes/5 → id = 5

🔹 POST crear cliente
👉 POST Sirve para CREAR datos

Se ejecuta cuando Angular hace algo como esto:

this.http.post<Cliente>('http://localhost:8080/clientes', cliente)

@PostMapping
public Cliente crearCliente(@RequestBody Cliente cliente) {
    return service.crear(cliente);
}

📌 URL:

POST http://localhost:8080/clientes

📦 Body (JSON):
{
  "nombre": "Ana",
  "email": "ana@mail.com",
  "telefono": "5555"
}

🔍 @RequestBody
👉 Convierte automáticamente el JSON en un objeto Cliente.
Spring hace esto por vos 🤝

🔹 PUT editar cliente
👉 PUT Sirve para EDITAR
@PutMapping("/{id}")
public Cliente editarCliente(
        @PathVariable Long id,
        @RequestBody Cliente cliente
) {
    return service.editar(id, cliente);
}

📌 URL:
PUT http://localhost:8080/clientes/3

📦 Body:
{
  "nombre": "Ana Editada",
  "email": "ana2@mail.com",
  "telefono": "9999"
}

👉 Usa:
id → para saber qué cliente
cliente → datos nuevos

🔹 DELETE eliminar cliente
👉 DELETE Sirve para eliminar
@DeleteMapping("/{id}")
public void eliminarCliente(@PathVariable Long id) {
    service.eliminar(id);
}

📌 URL:
DELETE http://localhost:8080/clientes/3

✔ No devuelve nada (void)
✔ Solo ejecuta la eliminación

 */