package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Producto producto) {
        this.entityManager.persist(producto);
    }

    @Override
    public Optional<Producto> read(Integer id) {
        Producto producto = this.entityManager.find(Producto.class, id);
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByNombre(String nombre) {
        TypedQuery<Producto> query = this.entityManager
                .createQuery("SELECT p FROM Producto p WHERE p.nombre = :nombre", Producto.class);
        query.setParameter("nombre", nombre);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<Producto> readAll() {
        TypedQuery<Producto> query = this.entityManager
                .createQuery("SELECT p FROM Producto p", Producto.class);
        return query.getResultList();
    }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Producto> readByNombreNative(String nombre) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos p WHERE p.prod_nombre = :nombre", Producto.class);
        myQuery.setParameter("nombre", nombre);
        return myQuery.getResultStream().findFirst();
    }

    @Override
    public List<Producto> buscarTodosNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos p", Producto.class);
        return myQuery.getResultList();
    }
}