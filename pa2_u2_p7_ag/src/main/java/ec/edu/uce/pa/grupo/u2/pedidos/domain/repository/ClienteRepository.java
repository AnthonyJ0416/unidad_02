package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {
    void create(Cliente cliente);

    Optional<Cliente> read(Integer id);

    Optional<Cliente> readByCorreo(String correo);

    List<Cliente> readAll();

    void update(Cliente cliente);

    void delete(Integer id);

    Optional<Cliente> readByCorreoNative(String correo);

    List<Cliente> buscarTodosNative();
}