package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Proveedor;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProveedorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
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
    public Optional<Proveedor> readByNombreEmpresa(String nombreEmpresa) {
        TypedQuery<Proveedor> query = this.entityManager
                .createQuery("SELECT p FROM Proveedor p WHERE p.nombreEmpresa = :nombreEmpresa", Proveedor.class);
        query.setParameter("nombreEmpresa", nombreEmpresa);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<Proveedor> readAll() {
        TypedQuery<Proveedor> query = this.entityManager
                .createQuery("SELECT p FROM Proveedor p", Proveedor.class);
        return query.getResultList();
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
    public Optional<Proveedor> readByNombreEmpresaNative(String nombreEmpresa) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM proveedores p WHERE p.prove_nombreEmpresa = :nombreEmpresa", Proveedor.class);
        myQuery.setParameter("nombreEmpresa", nombreEmpresa);
        return myQuery.getResultStream().findFirst();
    }

    @Override
    public List<Proveedor> buscarTodosNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM proveedores p", Proveedor.class);
        return myQuery.getResultList();
    }
}