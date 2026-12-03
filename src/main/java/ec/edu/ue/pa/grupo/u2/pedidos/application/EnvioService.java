package ec.edu.ue.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Envio;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EnvioService {

    @Inject
    private EnvioRepository envioRepository;

    public void guardar(Envio envio) {
        this.envioRepository.create(envio);
    }

    public Optional<Envio> buscarPorId(Integer id) {
        return this.envioRepository.read(id);
    }

    public List<Envio> buscarTodo() {
        return this.envioRepository.readAll();
    }

    public List<Envio> buscarTodoNative() {
        return this.envioRepository.readAllNative();
    }

    public Optional<Envio> buscarPorPedidoId(Integer pedidoId) {
        return this.envioRepository.readByOrderId(pedidoId);
    }

    public Optional<Envio> buscarPorPedidoIdNative(Integer pedidoId) {
        return this.envioRepository.readByOrderIdNative(pedidoId);
    }

    public void actualizar(Envio envio) {
        this.envioRepository.update(envio);
    }

    public void eliminar(Integer id) {
        this.envioRepository.delete(id);
    }

    public Optional<Envio> buscarPorPedidoIdNamed(Integer pedidoId) {
        return this.envioRepository.readByOrderIdNamed(pedidoId);
    }

    public Optional<Envio> buscarPorCiudadNamed(String ciudad) {
        return this.envioRepository.readByCityNamed(ciudad);
    }

    public Optional<Envio> buscarPorPedidoIdNamedNative(Integer pedidoId) {
        return this.envioRepository.readByOrderIdNamedNative(pedidoId);
    }

    public Optional<Envio> buscarPorCiudadNamedNative(String ciudad) {
        return this.envioRepository.readByCityNamedNative(ciudad);
    }

}