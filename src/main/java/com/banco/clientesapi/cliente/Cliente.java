package com.banco.clientesapi.cliente;

public class Cliente {

    private Long id;
    private String nombre;
    private String email;
    private String telefono;

    // 🔴 OBLIGATORIO para Jackson
    public Cliente() {}

    public Cliente(Long id, String nombre, String email, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}

/*
🧱 ¿Qué es esta clase?
public class Cliente {

Es una clase que representa un cliente del sistema.
Es simplemente una estructura de datos.

🔴 ¿Por qué es obligatorio el constructor vacío?
public Cliente() {}

Esto es obligatorio porque Spring usa Jackson para convertir JSON ⇄ Objeto Java.
Cuando enviás desde Angular algo como:

{
  "nombre": "Juan",
  "email": "juan@mail.com",
  "telefono": "1111"
}

Spring hace internamente algo así:

Cliente cliente = new Cliente();
cliente.setNombre("Juan");
cliente.setEmail("juan@mail.com");
cliente.setTelefono("1111");

Si no existe el constructor vacío → falla la deserialización.

Por eso es obligatorio.

🧠 Constructor con parámetros
public Cliente(Long id, String nombre, String email, String telefono)

Este lo usás cuando querés crear un objeto manualmente.


 */

