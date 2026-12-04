package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;

public interface FacturaRepository {

    public void create(Factura factura);

    public Optional<Factura> read(Integer id);

    public void update(Factura factura);

    public void delete(Integer id);

    public Optional<Factura> readByNumeroFactura(String numeroFactura);

    public List<Factura> readAll();

    // Named
    public Optional<Factura> readByNumeroFacturaNamed(String numeroFactura);

    public Optional<Factura> readByVendedorNamed(String nombreVendedor);

    // Named Native
    public Optional<Factura> readByNumeroFacturaNamedNative(String numeroFactura);

    public Optional<Factura> readByVendedorNamedNative(String nombreVendedor);
}