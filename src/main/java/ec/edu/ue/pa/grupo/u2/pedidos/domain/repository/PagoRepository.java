package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pago;

public interface PagoRepository {

    // create
    public void create(Pago pago);

    // read
    public Optional<Pago> read(Integer id);

    public Optional<Pago> readByOrderId(Integer pedidoId);

    public List<Pago> readAll();

    // update
    public void update(Pago pago);

    // delete
    public void delete(Integer id);

}