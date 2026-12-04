package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {
    void create(Producto producto);

    Optional<Producto> read(Integer id);

    Optional<Producto> readByNombre(String nombre);

    List<Producto> readAll();

    void update(Producto producto);

    void delete(Integer id);

    Optional<Producto> readByNombreNative(String nombre);

    List<Producto> buscarTodosNative();
}