package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public Optional<Cliente> read(Integer id) {
        Cliente cliente = this.entityManager.find(Cliente.class, id);
        return Optional.ofNullable(cliente);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Cliente> readByCorreo(String correo) {
        TypedQuery<Cliente> query = this.entityManager
                .createQuery("SELECT c FROM Cliente c WHERE c.correo = :correo", Cliente.class);
        query.setParameter("correo", correo);
        Cliente cliente = null;
        if (!query.getResultList().isEmpty()) {
            cliente = query.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager.createQuery("SELECT c FROM Cliente c", Cliente.class);
        return query.getResultList();
    }

    // Named
    @Override
    public Optional<Cliente> readByCorreoNamed(String correo) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorCorreo", Cliente.class);
        miQuery.setParameter("correo", correo);
        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNombreNamed(String nombre) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorNombre", Cliente.class);
        miQuery.setParameter("nombre", nombre);
        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    // Named Native
    @Override
    public Optional<Cliente> readByCorreoNamedNative(String correo) {
        TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery("Cliente.buscarPorCorreoNamedNative", Cliente.class);
        myQuery.setParameter("correo", correo);
        Cliente cliente = null;
        if (!myQuery.getResultList().isEmpty()) {
            cliente = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNombreNamedNative(String nombre) {
        TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery("Cliente.buscarPorNombreNamedNative", Cliente.class);
        myQuery.setParameter("nombre", nombre);
        Cliente cliente = null;
        if (!myQuery.getResultList().isEmpty()) {
            cliente = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }
}