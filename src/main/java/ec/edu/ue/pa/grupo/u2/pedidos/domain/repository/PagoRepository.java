package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pago;

public interface PagoRepository {

    public void create(Pago pago);

    public Optional<Pago> read(Integer id);

    public Optional<Pago> readByOrderId(Integer pedidoId);

    public Optional<Pago> readByOrderIdNamed(Integer pedidoId);

    public List<Pago> readAll();

    public Optional<Pago> readByOrderIdNative(Integer pedidoId);

    public Optional<Pago> readByPaymentMethodNamed(String metodoPago);

    public Optional<Pago> readByOrderIdNamedNative(Integer pedidoId);

    public Optional<Pago> readByPaymentMethodNamedNative(String metodoPago);

    public List<Pago> readAllNative();

    public void update(Pago pago);

    public void delete(Integer id);

}