package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {

    public void create(Producto producto);

    public Optional<Producto> read(Integer id);

    public void update(Producto producto);

    public void delete(Integer id);

    public Optional<Producto> readByNombre(String nombre);

    public List<Producto> readAll();

    // Named
    public Optional<Producto> readByNombreNamed(String nombre);

    public Optional<Producto> readByDescNamed(String descripcion);

    // Named Native
    public Optional<Producto> readByNombreNamedNative(String nombre);

    public Optional<Producto> readByDescNamedNative(String descripcion);
}