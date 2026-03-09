package com.banco.clientesapi.repository;

import com.banco.clientesapi.cliente.Cliente;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ClienteRepository {

    private final List<Cliente> clientes = new ArrayList<>();
    private Long idActual = 1L;

    public List<Cliente> findAll() {
        return clientes;
    }

    public Optional<Cliente> findById(Long id) {
        return clientes.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public Cliente save(Cliente cliente) {
        cliente.setId(idActual++);
        clientes.add(cliente);
        return cliente;
    }

    public Cliente update(Long id, Cliente clienteActualizado) {
        Cliente cliente = findById(id).orElseThrow();
        cliente.setNombre(clienteActualizado.getNombre());
        cliente.setEmail(clienteActualizado.getEmail());
        cliente.setTelefono(clienteActualizado.getTelefono());
        return cliente;
    }

    public void delete(Long id) {
        clientes.removeIf(c -> c.getId().equals(id));
    }
}

/*
@Repository
public class ClienteRepository {

@Repository le dice a Spring:
    “Esta clase se encarga del acceso a datos”.
Es un componente que Spring maneja automáticamente.

🧠 1️⃣  Esta línea es CLAVE
private final List<Cliente> clientes = new ArrayList<>();

💥 Esto significa:
No hay base de datos real.
Los datos se guardan en una lista en memoria.
Cuando apagás el backend → TODO se pierde.

En este repository:
👉 No se usa H2.
👉 No se usa JPA.
👉 No hay tabla.
👉 Es simulación.

🧠 2️⃣  El generador de ID
private Long idActual = 1L;

Esto simula un auto-increment.

Cada vez que guardás un cliente:
cliente.setId(idActual++);
Primer cliente → id 1
Segundo → id 2
etc.

🧠 3️⃣  Métodos CRUD simulados
📌 findAll()
public List<Cliente> findAll() {
    return clientes;
}

Devuelve toda la lista.

Equivalente SQL sería:
SELECT * FROM clientes;
Pero acá no hay SQL, es memoria.

📌 findById()
public Optional<Cliente> findById(Long id)

Optional<Cliente> significa:
“Puede que haya un Cliente… o puede que no.”
Es una forma elegante y segura de evitar null.

Busca en la lista usando streams:
clientes.stream()
    .filter(c -> c.getId().equals(id))
    .findFirst();

Es como hacer:
SELECT * FROM clientes WHERE id = ?

Pero en memoria.

clientes.stream()
Convierte la lista en un flujo.

.filter(c -> c.getId().equals(id))
Filtra los clientes que tengan ese id.

Es equivalente a:
if(c.getId().equals(id))

.findFirst()
Devuelve el primer elemento que cumple la condición.
Y devuelve un Optional.

📌 save()
public Cliente save(Cliente cliente)

Hace tres cosas:
Le asigna ID
Lo agrega a la lista
Lo devuelve

Simula:
INSERT INTO clientes ...

📌 update()
Busca el cliente por id y le cambia los campos.

Simula:
UPDATE clientes SET ...

Pero no reemplaza el objeto.
Modifica el existente.

📌 delete()
clientes.removeIf(c -> c.getId().equals(id));

Simula:
DELETE FROM clientes WHERE id = ?
*/

