package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    // create
    public void create(Pedido pedido);

    // update
    public Optional<Pedido> read(Integer id);

    public Optional<Pedido> readByNumber(String numero);

    public Optional<Pedido> readByNumberNamed(String numero);

    public Optional<Pedido> readByNumberNative(String numero);

   public Optional<Pedido> readByProductoNamed(String producto);

    public Optional<Pedido> readByNumberNamedNative(String numero);

   public Optional<Pedido> readByProductoNamedNative(String producto);

   public Optional<Pedido> readByNumberCriteria(String numero);

       public List<Pedido> readAll();


      public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo);

    public List<Pedido> readAllNative();

    // read
    public void update(Pedido pedido);

    // delete
    public void delete(Integer id);

}
