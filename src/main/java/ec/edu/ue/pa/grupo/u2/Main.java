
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

        Optional<Pedido> pedidoByNumberNamed = pedidoService.buscarPorNumeroNamed("12345");
        System.out.println("Pedido encontrado por número: " + pedidoByNumberNamed);


        Optional<Pedido> pedidoByProductoNamed = pedidoService.buscarPorProductoNamed("Producto 1");
        System.out.println("Pedido encontrado por producto: " + pedidoByProductoNamed);

        return 0 ;
}
}
