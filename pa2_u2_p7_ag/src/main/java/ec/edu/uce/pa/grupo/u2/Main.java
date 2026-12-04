package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.application.CajaService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.ClienteService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.FacturaService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.ProductoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.ProveedorService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Caja;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Proveedor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Inject
    private CajaService cajaService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private ProveedorService proveedorService;

    @Inject
    private FacturaService facturaService;

    @Inject
    private ProductoService productoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("HELLO QUARKUS!");

        // pedido
        Optional<Pedido> pedido = this.pedidoService.buscarPorId(100);
        if (pedido.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Pedido pedidoN = new Pedido();
        pedidoN.setProducto("Laptop");
        pedidoN.setPrecio(100.0);
        pedidoN.setFecha(LocalDateTime.now());
        pedidoN.setNumero("PED-0001");
        this.pedidoService.guardar(pedidoN);

        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("PED-0001");
        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por numero: " + pedidoByNumber.get());
            Pedido pedidoAct = pedidoByNumber.get();
            pedidoAct.setPrecio(150.0);
            this.pedidoService.actualizar(pedidoAct);
            System.out.println("Pedido actualizado: " + pedidoAct);
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        // producto
        Optional<Producto> producto = this.productoService.buscarPorId(100);
        if (producto.isPresent()) {
            System.out.println("Producto encontrado: " + producto.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        Producto productoN = new Producto();
        productoN.setNombre("Mouse Gamer");
        productoN.setPrecio(45.50);
        productoN.setDescripcion("Mouse RGB");
        productoN.setStock(25);
        this.productoService.guardar(productoN);

        Optional<Producto> productoByNombre = this.productoService.buscarPorNombre("Mouse Gamer");
        if (productoByNombre.isPresent()) {
            System.out.println("Producto encontrado por nombre: " + productoByNombre.get());
            Producto productoAct = productoByNombre.get();
            productoAct.setPrecio(49.90);
            productoAct.setStock(20);
            this.productoService.actualizar(productoAct);
            System.out.println("Producto actualizado: " + productoAct);
        } else {
            System.out.println("Producto no encontrado por nombre");
        }

        // proveedor
        Optional<Proveedor> proveedor = this.proveedorService.buscarPorId(100);
        if (proveedor.isPresent()) {
            System.out.println("Proveedor encontrado: " + proveedor.get());
        } else {
            System.out.println("Proveedor no encontrado");
        }

        Proveedor proveedorN = new Proveedor();
        proveedorN.setNombreEmpresa("TechSupply S.A.");
        proveedorN.setContacto("Carlos Perez");
        proveedorN.setTelefono("0998877665");
        proveedorN.setCiudad("Quito");
        this.proveedorService.guardar(proveedorN);

        Optional<Proveedor> proveedorByEmpresa = this.proveedorService.buscarPorNombreEmpresa("TechSupply S.A.");
        if (proveedorByEmpresa.isPresent()) {
            System.out.println("Proveedor encontrado por empresa: " + proveedorByEmpresa.get());
            Proveedor proveedorAct = proveedorByEmpresa.get();
            proveedorAct.setCiudad("Guayaquil");
            this.proveedorService.actualizar(proveedorAct);
            System.out.println("Proveedor actualizado: " + proveedorAct);
        } else {
            System.out.println("Proveedor no encontrado por empresa");
        }

        // caja
        Optional<Caja> caja = this.cajaService.buscarPorId(100);
        if (caja.isPresent()) {
            System.out.println("Caja encontrada: " + caja.get());
        } else {
            System.out.println("Caja no encontrada");
        }

        Caja cajaN = new Caja();
        cajaN.setNumeroCaja("CAJ-01");
        cajaN.setSaldoInicial(200.0);
        cajaN.setSaldoActual(200.0);
        cajaN.setAbierta(true);
        this.cajaService.guardar(cajaN);

        Optional<Caja> cajaByNumero = this.cajaService.buscarPorNumero("CAJ-01");
        if (cajaByNumero.isPresent()) {
            System.out.println("Caja encontrada por numero: " + cajaByNumero.get());
            Caja cajaAct = cajaByNumero.get();
            cajaAct.setSaldoActual(320.0);
            cajaAct.setAbierta(false);
            this.cajaService.actualizar(cajaAct);
            System.out.println("Caja actualizada: " + cajaAct);
        } else {
            System.out.println("Caja no encontrada por numero");
        }

        // cliente
        Optional<Cliente> cliente = this.clienteService.buscarPorId(100);
        if (cliente.isPresent()) {
            System.out.println("Cliente encontrado: " + cliente.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        Cliente clienteN = new Cliente();
        clienteN.setNombre("Ana Gomez");
        clienteN.setCorreo("ana.gomez@correo.com");
        clienteN.setTelefono("0987654321");
        clienteN.setDireccion("Quito");
        this.clienteService.guardar(clienteN);

        Optional<Cliente> clienteByCorreo = this.clienteService.buscarPorCorreo("ana.gomez@correo.com");
        if (clienteByCorreo.isPresent()) {
            System.out.println("Cliente encontrado por correo: " + clienteByCorreo.get());
            Cliente clienteAct = clienteByCorreo.get();
            clienteAct.setTelefono("0990001122");
            this.clienteService.actualizar(clienteAct);
            System.out.println("Cliente actualizado: " + clienteAct);
        } else {
            System.out.println("Cliente no encontrado por correo");
        }

        // factura
        Optional<Factura> factura = this.facturaService.buscarPorId(100);
        if (factura.isPresent()) {
            System.out.println("Factura encontrada: " + factura.get());
        } else {
            System.out.println("Factura no encontrada");
        }

        Factura facturaN = new Factura();
        facturaN.setNombreVendedor("Luis Mendoza");
        facturaN.setNumeroFactura("FAC-0001");
        facturaN.setTotal(145.50);
        facturaN.setFecha("2026-11-25");
        this.facturaService.guardar(facturaN);

        Optional<Factura> facturaByNumero = this.facturaService.buscarPorNumeroFactura("FAC-0001");
        if (facturaByNumero.isPresent()) {
            System.out.println("Factura encontrada por numero: " + facturaByNumero.get());
            Factura facturaAct = facturaByNumero.get();
            facturaAct.setTotal(160.00);
            this.facturaService.actualizar(facturaAct);
            System.out.println("Factura actualizada: " + facturaAct);
        } else {
            System.out.println("Factura no encontrada por numero");
        }

        return 0;
    }
}