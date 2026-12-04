package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Proveedor;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProveedorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ProveedorRepositoryImpl implements ProveedorRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Proveedor proveedor) {
        this.entityManager.persist(proveedor);
    }

    @Override
    public Optional<Proveedor> read(Integer id) {
        Proveedor proveedor = this.entityManager.find(Proveedor.class, id);
        return Optional.ofNullable(proveedor);
    }

    @Override
    public void update(Proveedor proveedor) {
        this.entityManager.merge(proveedor);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Proveedor> readByNombreEmpresa(String nombreEmpresa) {
        TypedQuery<Proveedor> query = this.entityManager
                .createQuery("SELECT p FROM Proveedor p WHERE p.nombreEmpresa = :nombreEmpresa", Proveedor.class);
        query.setParameter("nombreEmpresa", nombreEmpresa);
        Proveedor proveedor = null;
        if (!query.getResultList().isEmpty()) {
            proveedor = query.getResultList().get(0);
        }
        return Optional.ofNullable(proveedor);
    }

    @Override
    public List<Proveedor> readAll() {
        TypedQuery<Proveedor> query = this.entityManager.createQuery("SELECT p FROM Proveedor p", Proveedor.class);
        return query.getResultList();
    }

    // Named
    @Override
    public Optional<Proveedor> readByNombreEmpresaNamed(String nombreEmpresa) {
        TypedQuery<Proveedor> miQuery = this.entityManager.createNamedQuery("Proveedor.buscarPorNombreEmpresa", Proveedor.class);
        miQuery.setParameter("nombreEmpresa", nombreEmpresa);
        Proveedor proveedor = null;
        if (!miQuery.getResultList().isEmpty()) {
            proveedor = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(proveedor);
    }

    @Override
    public Optional<Proveedor> readByCiudadNamed(String ciudad) {
        TypedQuery<Proveedor> miQuery = this.entityManager.createNamedQuery("Proveedor.buscarPorCiudad", Proveedor.class);
        miQuery.setParameter("ciudad", ciudad);
        Proveedor proveedor = null;
        if (!miQuery.getResultList().isEmpty()) {
            proveedor = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(proveedor);
    }

    // Named Native
    @Override
    public Optional<Proveedor> readByNombreEmpresaNamedNative(String nombreEmpresa) {
        TypedQuery<Proveedor> myQuery = this.entityManager.createNamedQuery("Proveedor.buscarPorNombreEmpresaNamedNative", Proveedor.class);
        myQuery.setParameter("nombreEmpresa", nombreEmpresa);
        Proveedor proveedor = null;
        if (!myQuery.getResultList().isEmpty()) {
            proveedor = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(proveedor);
    }

    @Override
    public Optional<Proveedor> readByCiudadNamedNative(String ciudad) {
        TypedQuery<Proveedor> myQuery = this.entityManager.createNamedQuery("Proveedor.buscarPorCiudadNamedNative", Proveedor.class);
        myQuery.setParameter("ciudad", ciudad);
        Proveedor proveedor = null;
        if (!myQuery.getResultList().isEmpty()) {
            proveedor = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(proveedor);
    }
}