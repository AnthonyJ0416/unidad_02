package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;

public interface FacturaRepository {
    void create(Factura factura);

    Optional<Factura> read(Integer id);

    Optional<Factura> readByNumeroFactura(String numeroFactura);

    List<Factura> readAll();

    void update(Factura factura);

    void delete(Integer id);

    Optional<Factura> readByNumeroFacturaNative(String numeroFactura);

    List<Factura> buscarTodosNative();
}