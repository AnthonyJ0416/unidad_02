package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;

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

        // // crud pedido
        Pedido pedido = new Pedido();
        pedido.setProducto("Laptop");
        pedido.setPrecio(100.0);
        pedido.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido);

        Pedido pedidoBuscado = this.pedidoService.buscarPorId(pedido.getId());
        System.out.println("Pedido encontrado: " + pedidoBuscado);

        pedido.setPrecio(200.0);
        this.pedidoService.actualizar(pedido);

        Pedido pedidoActualizado = this.pedidoService.buscarPorId(pedido.getId());
        System.out.println("Pedido actualizado: " + pedidoActualizado);

        this.pedidoService.eliminar(pedido.getId());
        System.out.println("Pedido eliminado con ID: " + pedido.getId());

        // // crud caja
        Caja caja = new Caja();
        caja.setAbierta(false);
        caja.setNumeroCaja("01");
        caja.setSaldoInicial(100.0);
        caja.setSaldoActual(500.0);
        this.cajaService.guardar(caja);

        Caja cajaBuscada = this.cajaService.buscarPorId(caja.getId());
        System.out.println("Caja encontrada: " + cajaBuscada);

        caja.setAbierta(true);
        caja.setSaldoActual(750.0);
        this.cajaService.actualizar(caja);

        Caja cajaActualizada = this.cajaService.buscarPorId(caja.getId());
        System.out.println("Caja actualizada: " + cajaActualizada);

        this.cajaService.eliminar(caja.getId());
        System.out.println("Caja eliminada con ID: " + caja.getId());

        // crud factura
        Factura factura = new Factura();
        factura.setNombreVendedor("Carlos Pérez");
        factura.setNumeroFactura("FAC-001");
        factura.setTotal(150.75);
        factura.setFecha("2026-11-23");
        this.facturaService.guardar(factura);

        Factura facturaBuscada = this.facturaService.buscarPorId(factura.getId());
        System.out.println("Factura encontrada: " + facturaBuscada);

        factura.setTotal(180.00);
        factura.setNombreVendedor("Carlos Pérez M.");
        this.facturaService.actualizar(factura);

        Factura facturaActualizada = this.facturaService.buscarPorId(factura.getId());
        System.out.println("Factura actualizada: " + facturaActualizada);

        this.facturaService.eliminar(factura.getId());
        System.out.println("Factura eliminada con ID: " + factura.getId());

        // crud cliente
        Cliente cliente = new Cliente();
        cliente.setNombre("Ana Peralta");
        cliente.setCorreo("ana@correo.com");
        cliente.setTelefono("0991234567");
        cliente.setDireccion("Av. Amazonas");
        this.clienteService.guardar(cliente);

        Cliente clienteBuscado = this.clienteService.buscarPorId(cliente.getId());
        System.out.println("Cliente encontrado: " + clienteBuscado);

        cliente.setTelefono("0987654321");
        cliente.setDireccion("Av. Shyris");
        this.clienteService.actualizar(cliente);

        Cliente clienteActualizado = this.clienteService.buscarPorId(cliente.getId());
        System.out.println("Cliente actualizado: " + clienteActualizado);

        this.clienteService.eliminar(cliente.getId());
        System.out.println("Cliente eliminado con ID: " + cliente.getId());

        // // crud producto
        Producto producto = new Producto();
        producto.setNombre("Mouse inalámbrico");
        producto.setPrecio(25.50);
        producto.setDescripcion("Mouse óptico");
        producto.setStock(50);
        this.productoService.guardar(producto);

        Producto productoBuscado = this.productoService.buscarPorId(producto.getId());
        System.out.println("Producto encontrado: " + productoBuscado);

        producto.setPrecio(29.90);
        producto.setStock(40);
        this.productoService.actualizar(producto);

        Producto productoActualizado = this.productoService.buscarPorId(producto.getId());
        System.out.println("Producto actualizado: " + productoActualizado);

        this.productoService.eliminar(producto.getId());
        System.out.println("Producto eliminado con ID: " + producto.getId());

        // crud proveedor
        Proveedor proveedor = new Proveedor();
        proveedor.setNombreEmpresa("Distribuciones Paquito S.A.");
        proveedor.setContacto("Luis Morales");
        proveedor.setTelefono("02222222");
        proveedor.setCiudad("Quito");
        this.proveedorService.guardar(proveedor);

        Proveedor proveedorBuscado = this.proveedorService.buscarPorId(proveedor.getId());
        System.out.println("Proveedor encontrado: " + proveedorBuscado);

        proveedor.setTelefono("02333333");
        proveedor.setCiudad("Guayaquil");
        this.proveedorService.actualizar(proveedor);

        Proveedor proveedorActualizado = this.proveedorService.buscarPorId(proveedor.getId());
        System.out.println("Proveedor actualizado: " + proveedorActualizado);

        this.proveedorService.eliminar(proveedor.getId());
        System.out.println("Proveedor eliminado con ID: " + proveedor.getId());

        return 0;
    }
}