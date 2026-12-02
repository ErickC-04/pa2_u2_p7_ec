package ec.edu.ue.pa.grupo.u2;

import java.time.LocalDate;
import java.util.List;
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

        System.out.println("========== CREATE ==========");

        Pedido pedido2 = new Pedido();

        pedido2.setNumero("PED-017");
        pedido2.setProducto("Monitor");
        pedido2.setPrecio(250.00);
        pedido2.setFecha(LocalDate.now());

        pedidoService.guardar(pedido2);

        System.out.println("Pedido guardado: " + pedido2);

        System.out.println("\n========== READ POR ID ==========");

        Optional<Pedido> pedido =
                pedidoService.buscarPorId(pedido2.getId());

        if (pedido.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        System.out.println("\n========== READ BY NUMBER ==========");

        Optional<Pedido> pedidoByNumber =
                pedidoService.buscarPorNumero("PED-017");

        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por numero: "
                    + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        System.out.println("\n========== BUSCAR TODO JPQL ==========");

        List<Pedido> listaPedido = this.pedidoService.buscarTodo();

        for (Pedido x : listaPedido) {
            System.out.println(x.toString());
        }

        System.out.println("\n========== BUSCAR POR NUMERO NATIVE ==========");

        Optional<Pedido> pedido4 =
                pedidoService.buscarPorNumeroNative("PED-017");

        System.out.println("Buscar por numero native: " + pedido4);

        System.out.println("\n========== BUSCAR TODO NATIVE ==========");

        List<Pedido> listaPedido2 =
                this.pedidoService.buscarTodoNative();

        for (Pedido x1 : listaPedido2) {
            System.out.println(x1.toString());
        }


        System.out.println("\n========== CATEGORIA ==========");

        System.out.println("========== CREATE ==========");

        Categoria categoria2 = new Categoria();

        categoria2.setNombre("Computacion");
        categoria2.setDescripcion("Equipos de computacion");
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
                categoriaService.buscarPorNombre("Computacion");

        if (categoriaByName.isPresent()) {
            System.out.println("Categoria encontrada por nombre: "
                    + categoriaByName.get());
        } else {
            System.out.println("Categoria no encontrada por nombre");
        }

        System.out.println("\n========== BUSCAR TODO JPQL ==========");

        List<Categoria> listaCategoria =
                this.categoriaService.buscarTodo();

        for (Categoria x : listaCategoria) {
            System.out.println(x.toString());
        }

        System.out.println("\n========== BUSCAR POR NOMBRE NATIVE ==========");

        Optional<Categoria> categoria4 =
                categoriaService.buscarPorNombreNative("Computacion");

        System.out.println("Buscar por nombre native: " + categoria4);

        System.out.println("\n========== BUSCAR TODO NATIVE ==========");

        List<Categoria> listaCategoria2 =
                this.categoriaService.buscarTodoNative();

        for (Categoria x1 : listaCategoria2) {
            System.out.println(x1.toString());
        }


        System.out.println("\n========== CLIENTE ==========");

        System.out.println("========== CREATE ==========");

        Cliente cliente2 = new Cliente();

        cliente2.setNombre("Carlos");
        cliente2.setApellido("Lopez");
        cliente2.setCorreo("carlos17@gmail.com");
        cliente2.setTelefono("0987654321");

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
                clienteService.buscarPorCorreo("carlos17@gmail.com");

        if (clienteByEmail.isPresent()) {
            System.out.println("Cliente encontrado por correo: "
                    + clienteByEmail.get());
        } else {
            System.out.println("Cliente no encontrado por correo");
        }

        System.out.println("\n========== BUSCAR TODO JPQL ==========");

        List<Cliente> listaCliente =
                this.clienteService.buscarTodo();

        for (Cliente x : listaCliente) {
            System.out.println(x.toString());
        }

        System.out.println("\n========== BUSCAR POR CORREO NATIVE ==========");

        Optional<Cliente> cliente4 =
                clienteService.buscarPorCorreoNative("carlos17@gmail.com");

        System.out.println("Buscar por correo native: " + cliente4);

        System.out.println("\n========== BUSCAR TODO NATIVE ==========");

        List<Cliente> listaCliente2 =
                this.clienteService.buscarTodoNative();

        for (Cliente x1 : listaCliente2) {
            System.out.println(x1.toString());
        }


        System.out.println("\n========== ENVIO ==========");

        System.out.println("========== CREATE ==========");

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

        System.out.println("\n========== BUSCAR TODO JPQL ==========");

        List<Envio> listaEnvio =
                this.envioService.buscarTodo();

        for (Envio x : listaEnvio) {
            System.out.println(x.toString());
        }

        System.out.println("\n========== BUSCAR POR PEDIDO NATIVE ==========");

        Optional<Envio> envio4 =
                envioService.buscarPorPedidoIdNative(pedido2.getId());

        System.out.println("Buscar por pedido native: " + envio4);

        System.out.println("\n========== BUSCAR TODO NATIVE ==========");

        List<Envio> listaEnvio2 =
                this.envioService.buscarTodoNative();

        for (Envio x1 : listaEnvio2) {
            System.out.println(x1.toString());
        }


        System.out.println("\n========== PAGO ==========");

        System.out.println("========== CREATE ==========");

        Pago pago2 = new Pago();

        pago2.setPedidoId(pedido2.getId());
        pago2.setMonto(250.00);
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

        System.out.println("\n========== BUSCAR TODO JPQL ==========");

        List<Pago> listaPago =
                this.pagoService.buscarTodo();

        for (Pago x : listaPago) {
            System.out.println(x.toString());
        }

        System.out.println("\n========== BUSCAR POR PEDIDO NATIVE ==========");

        Optional<Pago> pago4 =
                pagoService.buscarPorPedidoIdNative(pedido2.getId());

        System.out.println("Buscar por pedido native: " + pago4);

        System.out.println("\n========== BUSCAR TODO NATIVE ==========");

        List<Pago> listaPago2 =
                this.pagoService.buscarTodoNative();

        for (Pago x1 : listaPago2) {
            System.out.println(x1.toString());
        }


        System.out.println("\n========== PRODUCTO ==========");

        System.out.println("========== CREATE ==========");

        Producto producto2 = new Producto();

        producto2.setNombre("Monitor");
        producto2.setCategoria("Computacion");
        producto2.setPrecio(250.00);
        producto2.setStock(15);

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
                productoService.buscarPorNombre("Monitor");

        if (productoByName.isPresent()) {
            System.out.println("Producto encontrado por nombre: "
                    + productoByName.get());
        } else {
            System.out.println("Producto no encontrado por nombre");
        }

        System.out.println("\n========== BUSCAR TODO JPQL ==========");

        List<Producto> listaProducto =
                this.productoService.buscarTodo();

        for (Producto x : listaProducto) {
            System.out.println(x.toString());
        }

        System.out.println("\n========== BUSCAR POR NOMBRE NATIVE ==========");

        Optional<Producto> producto4 =
                productoService.buscarPorNombreNative("Monitor");

        System.out.println("Buscar por nombre native: " + producto4);

        System.out.println("\n========== BUSCAR TODO NATIVE ==========");

        List<Producto> listaProducto2 =
                this.productoService.buscarTodoNative();

        for (Producto x1 : listaProducto2) {
            System.out.println(x1.toString());
        }

        System.out.println("\nJPQL: consultas orientadas a objetos");

        System.out.println("\n========== FIN DEL PROGRAMA ==========");

        return 0;
    }
}