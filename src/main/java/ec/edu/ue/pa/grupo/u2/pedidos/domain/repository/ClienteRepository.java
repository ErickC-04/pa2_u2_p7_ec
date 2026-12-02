package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    // create
    public void create(Cliente cliente);

    // read
    public Optional<Cliente> read(Integer id);

    public Optional<Cliente> readByEmail(String correo);

    public List<Cliente> readAll();

    // update
    public void update(Cliente cliente);

    // delete
    public void delete(Integer id);

}