package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Envio;

public interface EnvioRepository {

    // create
    public void create(Envio envio);

    // read
    public Optional<Envio> read(Integer id);

    public Optional<Envio> readByOrderId(Integer pedidoId);

    public List<Envio> readAll();

    // update
    public void update(Envio envio);

    // delete
    public void delete(Integer id);

}