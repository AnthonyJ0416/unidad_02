package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    public void create(Cliente cliente);

    public Optional<Cliente> read(Integer id);

    public void update(Cliente cliente);

    public void delete(Integer id);

    public Optional<Cliente> readByCorreo(String correo);

    public List<Cliente> readAll();

    // Named
    public Optional<Cliente> readByCorreoNamed(String correo);

    public Optional<Cliente> readByNombreNamed(String nombre);

    // Named Native
    public Optional<Cliente> readByCorreoNamedNative(String correo);

    public Optional<Cliente> readByNombreNamedNative(String nombre);
}