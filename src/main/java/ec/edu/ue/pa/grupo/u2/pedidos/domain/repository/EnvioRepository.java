package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Envio;

public interface EnvioRepository {

    public void create(Envio envio);

    public Optional<Envio> read(Integer id);

    public Optional<Envio> readByOrderId(Integer pedidoId);

    public Optional<Envio> readByOrderIdNamed(Integer pedidoId);

    public List<Envio> readAll();

    public Optional<Envio> readByOrderIdNative(Integer pedidoId);

    public Optional<Envio> readByCityNamed(String ciudad);

    public Optional<Envio> readByOrderIdNamedNative(Integer pedidoId);

    public Optional<Envio> readByCityNamedNative(String ciudad);

    public List<Envio> readAllNative();

    public void update(Envio envio);

    public void delete(Integer id);

}