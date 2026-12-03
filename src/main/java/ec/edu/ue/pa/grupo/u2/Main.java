package ec.edu.ue.pa.grupo.u2;

import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.ue.pa.grupo.u2.pedidos.application.CategoriaService;
import ec.edu.ue.pa.grupo.u2.pedidos.application.ClienteService;
import ec.edu.ue.pa.grupo.u2.pedidos.application.EnvioService;
import ec.edu.ue.pa.grupo.u2.pedidos.application.PagoService;
import ec.edu.ue.pa.grupo.u2.pedidos.application.ProductoService;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Categoria;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Envio;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pago;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Producto;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Inject
    private CategoriaService categoriaService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private EnvioService envioService;

    @Inject
    private PagoService pagoService;

    @Inject
    private ProductoService productoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Optional<Pedido> pedidoByNumberNamed =
                pedidoService.buscarPorNumeroNamed("PED-017");
        System.out.println("Pedido encontrado por numero: " + pedidoByNumberNamed);

        Optional<Pedido> pedidoByProductoNamed =
                pedidoService.buscarPorProductoNamed("Monitor");
        System.out.println("Pedido encontrado por producto: " + pedidoByProductoNamed);


        Optional<Categoria> categoriaByNameNamed =
                categoriaService.buscarPorNombreNamed("Computacion");
        System.out.println("Categoria encontrada por nombre: " + categoriaByNameNamed);

        Optional<Categoria> categoriaByTypeNamed =
                categoriaService.buscarPorTipoNamed("Electronica");
        System.out.println("Categoria encontrada por tipo: " + categoriaByTypeNamed);


        Optional<Cliente> clienteByEmailNamed =
                clienteService.buscarPorCorreoNamed("carlos17@gmail.com");
        System.out.println("Cliente encontrado por correo: " + clienteByEmailNamed);

        Optional<Cliente> clienteByNameNamed =
                clienteService.buscarPorNombreNamed("Carlos");
        System.out.println("Cliente encontrado por nombre: " + clienteByNameNamed);


        Optional<Envio> envioByOrderIdNamed =
                envioService.buscarPorPedidoIdNamed(1);
        System.out.println("Envio encontrado por pedido: " + envioByOrderIdNamed);

        Optional<Envio> envioByCityNamed =
                envioService.buscarPorCiudadNamed("Quito");
        System.out.println("Envio encontrado por ciudad: " + envioByCityNamed);


        Optional<Pago> pagoByOrderIdNamed =
                pagoService.buscarPorPedidoIdNamed(1);
        System.out.println("Pago encontrado por pedido: " + pagoByOrderIdNamed);

        Optional<Pago> pagoByPaymentMethodNamed =
                pagoService.buscarPorMetodoPagoNamed("Tarjeta");
        System.out.println("Pago encontrado por metodo de pago: " + pagoByPaymentMethodNamed);


        Optional<Producto> productoByNameNamed =
                productoService.buscarPorNombreNamed("Monitor");
        System.out.println("Producto encontrado por nombre: " + productoByNameNamed);

        Optional<Producto> productoByCategoryNamed =
                productoService.buscarPorCategoriaNamed("Computacion");
        System.out.println("Producto encontrado por categoria: " + productoByCategoryNamed);

        return 0;
    }
}