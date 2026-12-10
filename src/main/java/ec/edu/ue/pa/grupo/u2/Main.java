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

        System.out.println("Hello Quarkus!");

        Pedido pedido = new Pedido();
        pedido.setNumero("PED-020");
        pedido.setProducto("Laptop");
        pedido.setPrecio(850.0);
        pedido.setFecha(LocalDate.now());

        this.pedidoService.guardar(pedido);

        Optional<Pedido> pedido2 = this.pedidoService.buscarPorNumeroCriteria("PED-020");

        if (pedido2.isPresent()) {
            System.out.println("Pedido encontrado Criteria: " + pedido2.get());
        }

        System.out.println("Pedidos con filtros:");

        List<Pedido> pedidos = this.pedidoService.buscarTodoFiltros(null, "Laptop", 500.0);

        for (Pedido p : pedidos) {
            System.out.println(p);
        }

        return 0;
    }
}