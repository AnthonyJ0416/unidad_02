package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Proveedor;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProveedorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProveedorService {

    @Inject
    private ProveedorRepository proveedorRepository;

    public void guardar(Proveedor proveedor) {
        this.proveedorRepository.create(proveedor);
    }

    public Optional<Proveedor> buscarPorID(Integer id) {
        return this.proveedorRepository.read(id);
    }

    public Optional<Proveedor> buscarPorNombreEmpresa(String nombreEmpresa) {
        return this.proveedorRepository.readByNombreEmpresa(nombreEmpresa);
    }

    public List<Proveedor> readAll() {
        return this.proveedorRepository.readAll();
    }

    public void actualizar(Proveedor proveedor) {
        this.proveedorRepository.update(proveedor);
    }

    public void eliminar(Integer id) {
        this.proveedorRepository.delete(id);
    }

    // Named
    public Optional<Proveedor> buscarPorNombreEmpresaNamed(String nombreEmpresa) {
        return this.proveedorRepository.readByNombreEmpresaNamed(nombreEmpresa);
    }

    public Optional<Proveedor> buscarPorCiudadNamed(String ciudad) {
        return this.proveedorRepository.readByCiudadNamed(ciudad);
    }

    // Named Native
    public Optional<Proveedor> buscarPorNombreEmpresaNamedNative(String nombreEmpresa) {
        return this.proveedorRepository.readByNombreEmpresaNamedNative(nombreEmpresa);
    }

    public Optional<Proveedor> buscarPorCiudadNamedNative(String ciudad) {
        return this.proveedorRepository.readByCiudadNamedNative(ciudad);
    }
}