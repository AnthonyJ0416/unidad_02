package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Caja;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.CajaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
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
    public Optional<Caja> readByNumero(String numero) {
        TypedQuery<Caja> query = this.entityManager
                .createQuery("SELECT c FROM Caja c WHERE c.numero = :numero", Caja.class);
        query.setParameter("numero", numero);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<Caja> readAll() {
        TypedQuery<Caja> query = this.entityManager
                .createQuery("SELECT c FROM Caja c", Caja.class);
        return query.getResultList();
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
    public Optional<Caja> readByNumeroNative(String numero) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM cajas c WHERE c.caja_numero = :numero", Caja.class);
        myQuery.setParameter("numero", numero);
        return myQuery.getResultStream().findFirst();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Caja> buscarTodosNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM cajas c", Caja.class);
        return myQuery.getResultList();
    }
}