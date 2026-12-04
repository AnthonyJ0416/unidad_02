package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Override
    public int run(String... args) throws Exception {

        Pedido pedidoUno = new Pedido();
        pedidoUno.setPrecio(100.0);
        pedidoUno.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedidoUno);

        // 1. Auditoría por buscarPorProductoNamedNative
        Optional<Pedido> pedidoProductoNamedNative = this.pedidoService.buscarPorProductoNamedNative("laptop");
        if (pedidoProductoNamedNative.isPresent()) {
            System.out.println("Pedido encontrado por producto: " + pedidoProductoNamedNative.get());
        } else {
            System.out.println("Pedido no encontrado por producto ");
        }

        // 2. Auditoría por readByNumberCriteria
        Optional<Pedido> numeroNamedCriteria = this.pedidoService.readByNumberCriteria("PED-0001");
        if (numeroNamedCriteria.isPresent()) {
            System.out.println("Pedido encontrado por numero (Criteria): " + numeroNamedCriteria.get());
        } else {
            System.out.println("Pedido no encontrado por numero (Criteria)");
        }

        // 3. Auditoría por readAllFiltros
        List<Pedido> pedidosFiltrados = this.pedidoService.readAllFiltros("PED-0001", "lap", 50.0);
        System.out.println("Pedidos filtrados encontrados: " + pedidosFiltrados.size());
        for (Pedido p : pedidosFiltrados) {
            System.out.println(" - " + p);
        }

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
}