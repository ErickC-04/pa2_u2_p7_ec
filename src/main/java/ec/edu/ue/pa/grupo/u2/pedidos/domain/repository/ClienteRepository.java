package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    public void create(Cliente cliente);

    public Optional<Cliente> read(Integer id);

    public Optional<Cliente> readByEmail(String correo);

    public Optional<Cliente> readByEmailNamed(String correo);

    public List<Cliente> readAll();

    public Optional<Cliente> readByEmailNative(String correo);

    public Optional<Cliente> readByNameNamed(String nombre);

    public Optional<Cliente> readByEmailNamedNative(String correo);

    public Optional<Cliente> readByNameNamedNative(String nombre);

    public List<Cliente> readAllNative();

    public void update(Cliente cliente);

    public void delete(Integer id);

}