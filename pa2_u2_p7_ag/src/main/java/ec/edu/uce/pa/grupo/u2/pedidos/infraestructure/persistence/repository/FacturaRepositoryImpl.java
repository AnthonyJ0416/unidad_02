package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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
    public void update(Factura factura) {
        this.entityManager.merge(factura);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Factura> readByNumeroFactura(String numeroFactura) {
        TypedQuery<Factura> query = this.entityManager
                .createQuery("SELECT f FROM Factura f WHERE f.numeroFactura = :numeroFactura", Factura.class);
        query.setParameter("numeroFactura", numeroFactura);
        Factura factura = null;
        if (!query.getResultList().isEmpty()) {
            factura = query.getResultList().get(0);
        }
        return Optional.ofNullable(factura);
    }

    @Override
    public List<Factura> readAll() {
        TypedQuery<Factura> query = this.entityManager.createQuery("SELECT f FROM Factura f", Factura.class);
        return query.getResultList();
    }

    // Named
    @Override
    public Optional<Factura> readByNumeroFacturaNamed(String numeroFactura) {
        TypedQuery<Factura> miQuery = this.entityManager.createNamedQuery("Factura.buscarPorNumeroFactura", Factura.class);
        miQuery.setParameter("numeroFactura", numeroFactura);
        Factura factura = null;
        if (!miQuery.getResultList().isEmpty()) {
            factura = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(factura);
    }

    @Override
    public Optional<Factura> readByVendedorNamed(String nombreVendedor) {
        TypedQuery<Factura> miQuery = this.entityManager.createNamedQuery("Factura.buscarPorNombreVendedor", Factura.class);
        miQuery.setParameter("nombreVendedor", nombreVendedor);
        Factura factura = null;
        if (!miQuery.getResultList().isEmpty()) {
            factura = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(factura);
    }

    // Named Native
    @Override
    public Optional<Factura> readByNumeroFacturaNamedNative(String numeroFactura) {
        TypedQuery<Factura> myQuery = this.entityManager.createNamedQuery("Factura.buscarPorNumeroFacturaNamedNative", Factura.class);
        myQuery.setParameter("numeroFactura", numeroFactura);
        Factura factura = null;
        if (!myQuery.getResultList().isEmpty()) {
            factura = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(factura);
    }

    @Override
    public Optional<Factura> readByVendedorNamedNative(String nombreVendedor) {
        TypedQuery<Factura> myQuery = this.entityManager.createNamedQuery("Factura.buscarPorNombreVendedorNamedNative", Factura.class);
        myQuery.setParameter("nombreVendedor", nombreVendedor);
        Factura factura = null;
        if (!myQuery.getResultList().isEmpty()) {
            factura = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(factura);
    }
}