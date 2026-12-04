package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Caja;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.CajaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class CajaRepositoryImpl implements CajaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Caja caja) {
        this.entityManager.persist(caja);
    }

    @Override
    public Optional<Caja> read(Integer id) {
        Caja caja = this.entityManager.find(Caja.class, id);
        return Optional.ofNullable(caja);
    }

    @Override
    public void update(Caja caja) {
        this.entityManager.merge(caja);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Caja> readByNumero(String numero) {
        TypedQuery<Caja> query = this.entityManager
                .createQuery("SELECT c FROM Caja c WHERE c.numero = :numero", Caja.class);
        query.setParameter("numero", numero);
        Caja caja = null;
        if (!query.getResultList().isEmpty()) {
            caja = query.getResultList().get(0);
        }
        return Optional.ofNullable(caja);
    }

    @Override
    public List<Caja> readAll() {
        TypedQuery<Caja> query = this.entityManager.createQuery("SELECT c FROM Caja c", Caja.class);
        return query.getResultList();
    }

    // Named
    @Override
    public Optional<Caja> readByNumeroNamed(String numero) {
        TypedQuery<Caja> miQuery = this.entityManager.createNamedQuery("Caja.buscarPorNumero", Caja.class);
        miQuery.setParameter("numero", numero);
        Caja caja = null;
        if (!miQuery.getResultList().isEmpty()) {
            caja = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(caja);
    }

    @Override
    public Optional<Caja> readByEstadoNamed(boolean isAbierta) {
        TypedQuery<Caja> miQuery = this.entityManager.createNamedQuery("Caja.buscarPorEstado", Caja.class);
        miQuery.setParameter("isAbierta", isAbierta);
        Caja caja = null;
        if (!miQuery.getResultList().isEmpty()) {
            caja = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(caja);
    }

    // Named Native
    @Override
    public Optional<Caja> readByNumeroNamedNative(String numero) {
        TypedQuery<Caja> myQuery = this.entityManager.createNamedQuery("Caja.buscarPorNumeroNamedNative", Caja.class);
        myQuery.setParameter("numero", numero);
        Caja caja = null;
        if (!myQuery.getResultList().isEmpty()) {
            caja = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(caja);
    }

    @Override
    public Optional<Caja> readByEstadoNamedNative(boolean isAbierta) {
        TypedQuery<Caja> myQuery = this.entityManager.createNamedQuery("Caja.buscarPorEstadoNamedNative", Caja.class);
        myQuery.setParameter("isAbierta", isAbierta);
        Caja caja = null;
        if (!myQuery.getResultList().isEmpty()) {
            caja = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(caja);
    }
}