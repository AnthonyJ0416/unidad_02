package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepository facturaRepository;

    public void guardar(Factura factura) {
        this.facturaRepository.create(factura);
    }

    public Optional<Factura> buscarPorID(Integer id) {
        return this.facturaRepository.read(id);
    }

    public Optional<Factura> buscarPorNumeroFactura(String numeroFactura) {
        return this.facturaRepository.readByNumeroFactura(numeroFactura);
    }

    public List<Factura> readAll() {
        return this.facturaRepository.readAll();
    }

    public void actualizar(Factura factura) {
        this.facturaRepository.update(factura);
    }

    public void eliminar(Integer id) {
        this.facturaRepository.delete(id);
    }

    // Named
    public Optional<Factura> buscarPorNumeroFacturaNamed(String numeroFactura) {
        return this.facturaRepository.readByNumeroFacturaNamed(numeroFactura);
    }

    public Optional<Factura> buscarPorNombreVendedorNamed(String nombreVendedor) {
        return this.facturaRepository.readByVendedorNamed(nombreVendedor);
    }

    // Named Native
    public Optional<Factura> buscarPorNumeroFacturaNamedNative(String numeroFactura) {
        return this.facturaRepository.readByNumeroFacturaNamedNative(numeroFactura);
    }

    public Optional<Factura> buscarPorNombreVendedorNamedNative(String nombreVendedor) {
        return this.facturaRepository.readByVendedorNamedNative(nombreVendedor);
    }
}