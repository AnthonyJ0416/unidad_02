package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Proveedor;

public interface ProveedorRepository {
    void create(Proveedor proveedor);

    Optional<Proveedor> read(Integer id);

    Optional<Proveedor> readByNombreEmpresa(String nombreEmpresa);

    List<Proveedor> readAll();

    void update(Proveedor proveedor);

    void delete(Integer id);

    Optional<Proveedor> readByNombreEmpresaNative(String nombreEmpresa);

    List<Proveedor> buscarTodosNative();
}