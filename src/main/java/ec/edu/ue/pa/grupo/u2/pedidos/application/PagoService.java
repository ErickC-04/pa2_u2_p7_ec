package ec.edu.ue.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pago;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PagoService {

    @Inject
    private PagoRepository pagoRepository;

    public void guardar(Pago pago) {
        this.pagoRepository.create(pago);
    }

    public Optional<Pago> buscarPorId(Integer id) {
        return this.pagoRepository.read(id);
    }

    public List<Pago> buscarTodo() {
        return this.pagoRepository.readAll();
    }

    public List<Pago> buscarTodoNative() {
        return this.pagoRepository.readAllNative();
    }

    public Optional<Pago> buscarPorPedidoId(Integer pedidoId) {
        return this.pagoRepository.readByOrderId(pedidoId);
    }

    public Optional<Pago> buscarPorPedidoIdNative(Integer pedidoId) {
        return this.pagoRepository.readByOrderIdNative(pedidoId);
    }

    public void actualizar(Pago pago) {
        this.pagoRepository.update(pago);
    }

    public void eliminar(Integer id) {
        this.pagoRepository.delete(id);
    }

    public Optional<Pago> buscarPorPedidoIdNamed(Integer pedidoId) {
        return this.pagoRepository.readByOrderIdNamed(pedidoId);
    }

    public Optional<Pago> buscarPorMetodoPagoNamed(String metodoPago) {
        return this.pagoRepository.readByPaymentMethodNamed(metodoPago);
    }

    public Optional<Pago> buscarPorPedidoIdNamedNative(Integer pedidoId) {
        return this.pagoRepository.readByOrderIdNamedNative(pedidoId);
    }

    public Optional<Pago> buscarPorMetodoPagoNamedNative(String metodoPago) {
        return this.pagoRepository.readByPaymentMethodNamedNative(metodoPago);
    }

}