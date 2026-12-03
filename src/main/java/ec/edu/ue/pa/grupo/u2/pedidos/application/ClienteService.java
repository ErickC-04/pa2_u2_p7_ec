package ec.edu.ue.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public void guardar(Cliente cliente) {
        this.clienteRepository.create(cliente);
    }

    public Optional<Cliente> buscarPorId(Integer id) {
        return this.clienteRepository.read(id);
    }

    public List<Cliente> buscarTodo() {
        return this.clienteRepository.readAll();
    }

    public List<Cliente> buscarTodoNative() {
        return this.clienteRepository.readAllNative();
    }

    public Optional<Cliente> buscarPorCorreo(String correo) {
        return this.clienteRepository.readByEmail(correo);
    }

    public Optional<Cliente> buscarPorCorreoNative(String correo) {
        return this.clienteRepository.readByEmailNative(correo);
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepository.update(cliente);
    }

    public void eliminar(Integer id) {
        this.clienteRepository.delete(id);
    }

    public Optional<Cliente> buscarPorCorreoNamed(String correo) {
        return this.clienteRepository.readByEmailNamed(correo);
    }

    public Optional<Cliente> buscarPorNombreNamed(String nombre) {
        return this.clienteRepository.readByNameNamed(nombre);
    }

    public Optional<Cliente> buscarPorCorreoNamedNative(String correo) {
        return this.clienteRepository.readByEmailNamedNative(correo);
    }

    public Optional<Cliente> buscarPorNombreNamedNative(String nombre) {
        return this.clienteRepository.readByNameNamedNative(nombre);
    }

}