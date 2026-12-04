package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Proveedor;

public interface ProveedorRepository {

    public void create(Proveedor proveedor);

    public Optional<Proveedor> read(Integer id);

    public void update(Proveedor proveedor);

    public void delete(Integer id);

    public Optional<Proveedor> readByNombreEmpresa(String nombreEmpresa);

    public List<Proveedor> readAll();

    // Named
    public Optional<Proveedor> readByNombreEmpresaNamed(String nombreEmpresa);

    public Optional<Proveedor> readByCiudadNamed(String ciudad);

    // Named Native
    public Optional<Proveedor> readByNombreEmpresaNamedNative(String nombreEmpresa);

    public Optional<Proveedor> readByCiudadNamedNative(String ciudad);
}