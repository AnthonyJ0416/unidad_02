package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class FacturaRepositoryImpl implements FacturaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Factura factura) {
        this.entityManager.persist(factura);
    }

    @Override
    public Optional<Factura> read(Integer id) {
        Factura factura = this.entityManager.find(Factura.class, id);
        return Optional.ofNullable(factura);
    }

    @Override
    public Optional<Factura> readByNumeroFactura(String numeroFactura) {
        TypedQuery<Factura> query = this.entityManager
                .createQuery("SELECT f FROM Factura f WHERE f.numeroFactura = :numeroFactura", Factura.class);
        query.setParameter("numeroFactura", numeroFactura);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<Factura> readAll() {
        TypedQuery<Factura> query = this.entityManager
                .createQuery("SELECT f FROM Factura f", Factura.class);
        return query.getResultList();
    }

    @Override
    public void update(Factura factura) {
        this.entityManager.merge(factura);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Factura> readByNumeroFacturaNative(String numeroFactura) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM facturas f WHERE f.fact_numFactura = :numeroFactura", Factura.class);
        myQuery.setParameter("numeroFactura", numeroFactura);
        return myQuery.getResultStream().findFirst();
    }

    @Override
    public List<Factura> buscarTodosNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM facturas f", Factura.class);
        return myQuery.getResultList();
    }
}