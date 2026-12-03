package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Typed;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido);

    }

    @Override
    public Optional<Pedido> read(Integer id) {

        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);

    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pedido> readByNumber(String numero) {
        TypedQuery<Pedido> query = this.entityManager
                .createQuery("SELECT p FROM Pedido p WHERE p.numero = :numeroVariable", Pedido.class);
        query.setParameter("numeroVariable", numero);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {

            pedido = query.getResultList().get(0);

        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAll() {

        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p", Pedido.class);

        return query.getResultList();
    }

    // buscar por numero native
    @Override
    public Optional<Pedido> readByNumberNative(String numero) {

        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero",
                Pedido.class);

        myQuery.setParameter("numero", numero);

        return Optional.ofNullable((Pedido) myQuery.getSingleResult());

    }

    // buscar todo native
    @Override
    public List<Pedido> readAllNative() {

        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos",
                Pedido.class);

        return myQuery.getResultList();
    }

    // buscar por numero Named
    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {

        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {

            pedido = miQuery.getResultList().get(0);

        }
        return Optional.ofNullable(pedido);

    }

    // buscar por producto Named
    @Override
    public Optional<Pedido> readByProductNamed(String producto) {

        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {

            pedido = miQuery.getResultList().get(0);

        }
        return Optional.ofNullable(pedido);

    }

    // buscar por numero Named Native

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {

        TypedQuery<Pedido> myQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumeroNamedNative",
                Pedido.class);
        myQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!myQuery.getResultList().isEmpty()) {
            pedido = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);

    }

    // buscar por producto Named Native
    @Override
    public Optional<Pedido> readByProductNamedNative(String producto) {

        TypedQuery<Pedido> myQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative",
                Pedido.class);
        myQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!myQuery.getResultList().isEmpty()) {
            pedido = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);

    }

    @Override
    public Optional<Pedido> readByNumberCriteria(String numeroParametro) {
        // 1.Creamos la clase que va a construir la consulta
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
        // 2.Defino que va a responder la consulta
        CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);
        // 3. definimos a la que consutlamos
        Root<Pedido> entidad = miQuery.from(Pedido.class);
        // 4. Definimos las condiciones de la consulta, cada condicion es un predicado
        // que puede ser AND() u OR()
        Predicate condicion = miBuilder.equal(entidad.get("numero"), numeroParametro);
        // 5. definimos el SELECT
        miQuery.select(entidad).where(condicion);

        TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);

    }

    @Override
    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo) {
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);
        Root<Pedido> entidad = miQuery.from(Pedido.class);
        List<Predicate> condiciones = new ArrayList<>();

        if (numero != null) {
            Predicate condiicionNumero = miBuilder.equal(entidad.get("numero"), numero);
            condiciones.add(condiicionNumero);

        }

        if (producto != null) {
            Predicate condicionProducto = miBuilder.like(entidad.get("producto"), "%" + producto + "%");
            condiciones.add(condicionProducto);
        }

        if (precioMinimo != null) {
            // producto like %prodcuto%
            Predicate condicionPrecio = miBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo);
            condiciones.add(condicionPrecio);

        }
        // precio>=precioMinimo
        miQuery.select(entidad).where(condiciones);

        TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);

        return query.getResultList();

    }

}
