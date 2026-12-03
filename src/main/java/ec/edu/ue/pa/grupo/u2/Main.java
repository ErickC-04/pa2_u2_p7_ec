package ec.edu.ue.pa.grupo.u2;

import java.time.LocalDate;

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

        System.out.println("\n========== PEDIDO ==========");

        Pedido pedido = new Pedido();

        pedido.setNumero("PED-019");
        pedido.setProducto("Mouse");
        pedido.setPrecio(50.00);
        pedido.setFecha(LocalDate.now());

        pedidoService.guardar(pedido);

        System.out.println("Pedido guardado: " + pedido);

        System.out.println("Pedido por numero (Named): "
                + pedidoService.buscarPorNumeroNamed("PED-019"));

        System.out.println("Pedido por producto (Named): "
                + pedidoService.buscarPorProductoNamed("Mouse"));

        System.out.println("Pedido por numero (Named Native): "
                + pedidoService.buscarPorNumeroNamedNative("PED-019"));

        System.out.println("Pedido por producto (Named Native): "
                + pedidoService.buscarPorProductoNamedNative("Mouse"));


        System.out.println("\n========== CATEGORIA ==========");

        Categoria categoria = new Categoria();

        categoria.setNombre("Accesorios");
        categoria.setDescripcion("Accesorios de computacion");
        categoria.setEstado("Activo");
        categoria.setTipo("Perifericos");

        categoriaService.guardar(categoria);

        System.out.println("Categoria guardada: " + categoria);

        System.out.println("Categoria por nombre (Named): "
                + categoriaService.buscarPorNombreNamed("Accesorios"));

        System.out.println("Categoria por tipo (Named): "
                + categoriaService.buscarPorTipoNamed("Perifericos"));

        System.out.println("Categoria por nombre (Named Native): "
                + categoriaService.buscarPorNombreNamedNative("Accesorios"));

        System.out.println("Categoria por tipo (Named Native): "
                + categoriaService.buscarPorTipoNamedNative("Perifericos"));


        System.out.println("\n========== CLIENTE ==========");

        Cliente cliente = new Cliente();

        cliente.setNombre("Ana");
        cliente.setApellido("Lopez");
        cliente.setCorreo("ana19@gmail.com");
        cliente.setTelefono("0998765432");

        clienteService.guardar(cliente);

        System.out.println("Cliente guardado: " + cliente);

        System.out.println("Cliente por correo (Named): "
                + clienteService.buscarPorCorreoNamed("ana19@gmail.com"));

        System.out.println("Cliente por nombre (Named): "
                + clienteService.buscarPorNombreNamed("Ana"));

        System.out.println("Cliente por correo (Named Native): "
                + clienteService.buscarPorCorreoNamedNative("ana19@gmail.com"));

        System.out.println("Cliente por nombre (Named Native): "
                + clienteService.buscarPorNombreNamedNative("Ana"));


        System.out.println("\n========== ENVIO ==========");

        Envio envio = new Envio();

        envio.setPedidoId(pedido.getId());
        envio.setDireccion("Av. Principal");
        envio.setCiudad("Cuenca");
        envio.setEstado("Pendiente");

        envioService.guardar(envio);

        System.out.println("Envio guardado: " + envio);

        System.out.println("Envio por pedido (Named): "
                + envioService.buscarPorPedidoIdNamed(pedido.getId()));

        System.out.println("Envio por ciudad (Named): "
                + envioService.buscarPorCiudadNamed("Cuenca"));

        System.out.println("Envio por pedido (Named Native): "
                + envioService.buscarPorPedidoIdNamedNative(pedido.getId()));

        System.out.println("Envio por ciudad (Named Native): "
                + envioService.buscarPorCiudadNamedNative("Cuenca"));


        System.out.println("\n========== PAGO ==========");

        Pago pago = new Pago();

        pago.setPedidoId(pedido.getId());
        pago.setMonto(50.00);
        pago.setMetodoPago("Transferencia");
        pago.setEstado("Pagado");

        pagoService.guardar(pago);

        System.out.println("Pago guardado: " + pago);

        System.out.println("Pago por pedido (Named): "
                + pagoService.buscarPorPedidoIdNamed(pedido.getId()));

        System.out.println("Pago por metodo (Named): "
                + pagoService.buscarPorMetodoPagoNamed("Transferencia"));

        System.out.println("Pago por pedido (Named Native): "
                + pagoService.buscarPorPedidoIdNamedNative(pedido.getId()));

        System.out.println("Pago por metodo (Named Native): "
                + pagoService.buscarPorMetodoPagoNamedNative("Transferencia"));


        System.out.println("\n========== PRODUCTO ==========");

        Producto producto = new Producto();

        producto.setNombre("Mouse");
        producto.setCategoria("Accesorios");
        producto.setPrecio(50.00);
        producto.setStock(20);

        productoService.guardar(producto);

        System.out.println("Producto guardado: " + producto);

        System.out.println("Producto por nombre (Named): "
                + productoService.buscarPorNombreNamed("Mouse"));

        System.out.println("Producto por categoria (Named): "
                + productoService.buscarPorCategoriaNamed("Accesorios"));

        System.out.println("Producto por nombre (Named Native): "
                + productoService.buscarPorNombreNamedNative("Mouse"));

        System.out.println("Producto por categoria (Named Native): "
                + productoService.buscarPorCategoriaNamedNative("Accesorios"));

        System.out.println("\n========== FIN DEL PROGRAMA ==========");

        return 0;
    }
}