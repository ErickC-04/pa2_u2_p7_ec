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

        System.out.println("========== PEDIDO ==========");

        Pedido pedido2 = new Pedido();

        pedido2.setNumero("PED-001");
        pedido2.setProducto("Laptop");
        pedido2.setPrecio(850.00);

        pedidoService.guardar(pedido2);

        System.out.println("Pedido guardado: " + pedido2);

        System.out.println("\n========== READ POR ID ==========");

        Optional<Pedido> pedido = pedidoService.buscarPorId(pedido2.getId());

        if (pedido.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        System.out.println("\n========== READ BY NUMBER ==========");

        Optional<Pedido> pedidoByNumber =
                pedidoService.buscarPorNumero("PED-001");

        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por numero: "
                    + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }


        System.out.println("\n========== CATEGORIA ==========");

        Categoria categoria2 = new Categoria();

        categoria2.setNombre("Tecnologia");
        categoria2.setDescripcion("Productos tecnologicos");
        categoria2.setEstado("Activo");
        categoria2.setTipo("Electronica");

        categoriaService.guardar(categoria2);

        System.out.println("Categoria guardada: " + categoria2);

        System.out.println("\n========== READ POR ID ==========");

        Optional<Categoria> categoria =
                categoriaService.buscarPorId(categoria2.getId());

        if (categoria.isPresent()) {
            System.out.println("Categoria encontrada: " + categoria.get());
        } else {
            System.out.println("Categoria no encontrada");
        }

        System.out.println("\n========== READ BY NAME ==========");

        Optional<Categoria> categoriaByName =
                categoriaService.buscarPorNombre("Tecnologia");

        if (categoriaByName.isPresent()) {
            System.out.println("Categoria encontrada por nombre: "
                    + categoriaByName.get());
        } else {
            System.out.println("Categoria no encontrada por nombre");
        }


        System.out.println("\n========== CLIENTE ==========");

        Cliente cliente2 = new Cliente();

        cliente2.setNombre("Juan");
        cliente2.setApellido("Perez");
        cliente2.setCorreo("juan@gmail.com");
        cliente2.setTelefono("0991234567");

        clienteService.guardar(cliente2);

        System.out.println("Cliente guardado: " + cliente2);

        System.out.println("\n========== READ POR ID ==========");

        Optional<Cliente> cliente =
                clienteService.buscarPorId(cliente2.getId());

        if (cliente.isPresent()) {
            System.out.println("Cliente encontrado: " + cliente.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        System.out.println("\n========== READ BY EMAIL ==========");

        Optional<Cliente> clienteByEmail =
                clienteService.buscarPorCorreo("juan@gmail.com");

        if (clienteByEmail.isPresent()) {
            System.out.println("Cliente encontrado por correo: "
                    + clienteByEmail.get());
        } else {
            System.out.println("Cliente no encontrado por correo");
        }


        System.out.println("\n========== ENVIO ==========");

        Envio envio2 = new Envio();

        envio2.setPedidoId(pedido2.getId());
        envio2.setDireccion("Av. Amazonas");
        envio2.setCiudad("Quito");
        envio2.setEstado("Pendiente");

        envioService.guardar(envio2);

        System.out.println("Envio guardado: " + envio2);

        System.out.println("\n========== READ POR ID ==========");

        Optional<Envio> envio =
                envioService.buscarPorId(envio2.getId());

        if (envio.isPresent()) {
            System.out.println("Envio encontrado: " + envio.get());
        } else {
            System.out.println("Envio no encontrado");
        }

        System.out.println("\n========== READ BY ORDER ID ==========");

        Optional<Envio> envioByOrderId =
                envioService.buscarPorPedidoId(pedido2.getId());

        if (envioByOrderId.isPresent()) {
            System.out.println("Envio encontrado por pedido: "
                    + envioByOrderId.get());
        } else {
            System.out.println("Envio no encontrado por pedido");
        }


        System.out.println("\n========== PAGO ==========");

        Pago pago2 = new Pago();

        pago2.setPedidoId(pedido2.getId());
        pago2.setMonto(850.00);
        pago2.setMetodoPago("Tarjeta");
        pago2.setEstado("Pagado");

        pagoService.guardar(pago2);

        System.out.println("Pago guardado: " + pago2);

        System.out.println("\n========== READ POR ID ==========");

        Optional<Pago> pago =
                pagoService.buscarPorId(pago2.getId());

        if (pago.isPresent()) {
            System.out.println("Pago encontrado: " + pago.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        System.out.println("\n========== READ BY ORDER ID ==========");

        Optional<Pago> pagoByOrderId =
                pagoService.buscarPorPedidoId(pedido2.getId());

        if (pagoByOrderId.isPresent()) {
            System.out.println("Pago encontrado por pedido: "
                    + pagoByOrderId.get());
        } else {
            System.out.println("Pago no encontrado por pedido");
        }


        System.out.println("\n========== PRODUCTO ==========");

        Producto producto2 = new Producto();

        producto2.setNombre("Laptop");
        producto2.setCategoria("Tecnologia");
        producto2.setPrecio(850.00);
        producto2.setStock(10);

        productoService.guardar(producto2);

        System.out.println("Producto guardado: " + producto2);

        System.out.println("\n========== READ POR ID ==========");

        Optional<Producto> producto =
                productoService.buscarPorId(producto2.getId());

        if (producto.isPresent()) {
            System.out.println("Producto encontrado: " + producto.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        System.out.println("\n========== READ BY NAME ==========");

        Optional<Producto> productoByName =
                productoService.buscarPorNombre("Laptop");

        if (productoByName.isPresent()) {
            System.out.println("Producto encontrado por nombre: "
                    + productoByName.get());
        } else {
            System.out.println("Producto no encontrado por nombre");
        }

        System.out.println("\nJPQL: consultas orientadas a objetos");

        System.out.println("\n========== FIN DEL PROGRAMA ==========");

        return 0;
    }
}