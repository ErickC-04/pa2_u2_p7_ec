
package ec.edu.ue.pa.grupo.u2;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        
       
        Pedido pedido = new Pedido();

        pedido.setNumero("PED-001");
        pedido.setProducto("Producto 1");
        pedido.setPrecio(500.00);
        pedido.setFecha(LocalDate.now());

        pedidoService.guardar(pedido);

        System.out.println("Pedido guardado: " + pedido);

        // ========== BUSCAR POR NUMERO NAMED ==========
        System.out.println("\n========== READ BY NUMBER NAMED ==========");

        Optional<Pedido> pedidoByNumberNamed =pedidoService.buscarPorNumeroNamed("PED-001");

        if (pedidoByNumberNamed.isPresent()) {
            System.out.println("Pedido encontrado por número: "
                    + pedidoByNumberNamed.get());
        } else {
            System.out.println("Pedido no encontrado por número");
        }

        // ========== BUSCAR POR PRODUCTO NAMED ==========
        System.out.println("\n========== READ BY PRODUCTO NAMED ==========");

        Optional<Pedido> pedidoByProductoNamed =
                pedidoService.buscarPorProductoNamed("Producto 1");

        if (pedidoByProductoNamed.isPresent()) {
            System.out.println("Pedido encontrado por producto: "
                    + pedidoByProductoNamed.get());
        } else {
            System.out.println("Pedido no encontrado por producto");
        }

        System.out.println("\n========== READ BY NUMBER NAMED NATIVE ==========");
        Optional<Pedido> pedidoByNumberNamedNative =
                pedidoService.buscarPorNumeroNamedNative("PED-001");
                if(pedidoByNumberNamedNative.isPresent()) {
                    System.out.println("Pedido encontrado por número (Named Native): "
                            + pedidoByNumberNamedNative.get());
                } else {
                    System.out.println("Pedido no encontrado por número (Named Native)");
                }
        Optional<Pedido> pedidoByProductoNamedNative =
                pedidoService.buscarPorProductoNamedNative("Producto 1");
        if(pedidoByProductoNamedNative.isPresent()) {
            System.out.println("Pedido encontrado por producto (Named Native): "
                    + pedidoByProductoNamedNative.get());
        } else {
            System.out.println("Pedido no encontrado por producto (Named Native)");
        }

        // metodo  usando Criteria sensillo
        Optional<Pedido> pedidoByNumberCriteria =
                pedidoService.buscarPorNumeroCriteria("PED-001");
        if(pedidoByNumberCriteria.isPresent()) {
            System.out.println("Pedido encontrado por número (Criteria): "
                    + pedidoByNumberCriteria.get());
        } else {
            System.out.println("Pedido no encontrado por número (Criteria)");
        }

       // ========== SQL 1: TODOS LOS FILTROS ==========

System.out.println("\n========== SQL 1 ==========");

List<Pedido> pedidos1 = pedidoService.buscarTodoFiltros(
        "PED-001", "Producto 1", 400.00);

for (Pedido p : pedidos1) {
    System.out.println(p);
}


// ========== SQL 2: SOLO NUMERO ==========

System.out.println("\n========== SQL 2 ==========");

List<Pedido> pedidos2 = pedidoService.buscarTodoFiltros(
        "PED-001", null, null);

for (Pedido p : pedidos2) {
    System.out.println(p);
}


// ========== SQL 3: SOLO PRODUCTO ==========

System.out.println("\n========== SQL 3 ==========");

List<Pedido> pedidos3 = pedidoService.buscarTodoFiltros(
        null, "Producto 1", null);

for (Pedido p : pedidos3) {
    System.out.println(p);
}


// ========== SQL 4: SOLO PRECIO ==========

System.out.println("\n========== SQL 4 ==========");

List<Pedido> pedidos4 = pedidoService.buscarTodoFiltros(
        null, null, 400.00);

for (Pedido p : pedidos4) {
    System.out.println(p);
}

return 0;


        
    }
}
