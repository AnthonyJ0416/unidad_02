package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Producto> readByNombre(String nombre) {
        TypedQuery<Producto> query = this.entityManager
                .createQuery("SELECT p FROM Producto p WHERE p.nombre = :nombre", Producto.class);
        query.setParameter("nombre", nombre);
        Producto producto = null;
        if (!query.getResultList().isEmpty()) {
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public List<Producto> readAll() {
        TypedQuery<Producto> query = this.entityManager.createQuery("SELECT p FROM Producto p", Producto.class);
        return query.getResultList();
    }

    // Named
    @Override
    public Optional<Producto> readByNombreNamed(String nombre) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombre", Producto.class);
        miQuery.setParameter("nombre", nombre);
        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByDescNamed(String descripcion) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorDescripcion", Producto.class);
        miQuery.setParameter("descripcion", descripcion);
        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    // Named Native
    @Override
    public Optional<Producto> readByNombreNamedNative(String nombre) {
        TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombreNamedNative", Producto.class);
        myQuery.setParameter("nombre", nombre);
        Producto producto = null;
        if (!myQuery.getResultList().isEmpty()) {
            producto = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByDescNamedNative(String descripcion) {
        TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorDescripcionNamedNative", Producto.class);
        myQuery.setParameter("descripcion", descripcion);
        Producto producto = null;
        if (!myQuery.getResultList().isEmpty()) {
            producto = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }
}