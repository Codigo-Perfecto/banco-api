package com.banco.clientesapi.service;

import com.banco.clientesapi.cliente.Cliente;
import com.banco.clientesapi.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> obtenerTodos() {
        return repository.findAll();
    }

    public Cliente obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Cliente crear(Cliente cliente) {
        return repository.save(cliente);
    }

    public Cliente editar(Long id, Cliente cliente) {
        return repository.update(id, cliente);
    }

    public void eliminar(Long id) {
        repository.delete(id);
    }
}

/*
@Service
public class ClienteService {

🔹 ¿Qué significa @Service?

Le dice a Spring:
    "Esta clase es parte de la lógica de negocio. Creá un objeto automáticamente y administralo."
Spring la registra como un Bean dentro del contexto.

🔹 Inyección de dependencia
private final ClienteRepository repository;

public ClienteService(ClienteRepository repository) {
    this.repository = repository;
}

Esto es inyección por constructor.
Spring automáticamente:
Crea un objeto ClienteRepository
Lo pasa al constructor
Lo asigna a this.repository
Vos no hacés new ClienteRepository() en ningún lado.
Spring lo hace por vos.

1️⃣  obtenerTodos()
public List<Cliente> obtenerTodos() {
    return repository.findAll();
}

¿Qué hace?
Llama al repository para traer todos los clientes de la base.
Internamente:
SELECT * FROM cliente;
Devuelve una lista.


2️⃣  obtenerPorId(Long id)
public Cliente obtenerPorId(Long id) {
    return repository.findById(id).orElseThrow();
}

¿Qué hace?
Busca un cliente por id.

Internamente:
SELECT * FROM cliente WHERE id = ?

¿Qué devuelve findById()?
Devuelve un Optional<Cliente>.

Por eso usás:
.orElseThrow();

Si no existe el cliente:
👉 Lanza excepción
👉 Devuelve error 500 (por ahora)


3️⃣  crear(Cliente cliente)
public Cliente crear(Cliente cliente) {
    return repository.save(cliente);
}

¿Qué hace?
Inserta un nuevo cliente.

Internamente:
INSERT INTO cliente ...

Y devuelve el cliente ya guardado (con id generado).


4️⃣  editar(Long id, Cliente cliente)
public Cliente editar(Long id, Cliente cliente) {
    return repository.update(id, cliente);
}

En JPA normalmente se usa save() también para actualizar.
Pero vos tenés un método update() personalizado en el repository.
Eso significa que tu ClienteRepository probablemente no es un JpaRepository estándar, sino algo hecho a mano.
Después podemos analizar ese archivo.


5️⃣  eliminar(Long id)
public void eliminar(Long id) {
    repository.delete(id);
}

Elimina un cliente por id.

Internamente:
DELETE FROM cliente WHERE id = ?

🧠 ¿Por qué existe el Service si podría llamar al repository directo desde el controller?

Porque el service:

Permite agregar lógica de negocio
Permite validar reglas
Mantiene limpio el controller
Hace el código más profesional
*/