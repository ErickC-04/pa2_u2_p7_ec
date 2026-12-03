package ec.edu.ue.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public Optional<Cliente> read(Integer id) {
        Cliente cliente = this.entityManager.find(Cliente.class, id);
        return Optional.ofNullable(cliente);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        Optional<Cliente> cliente = this.read(id);
        cliente.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query2 = this.entityManager.createQuery(
                "SELECT c FROM Cliente c",
                Cliente.class);

        return query2.getResultList();
    }

    @Override
    public Optional<Cliente> readByEmail(String correo) {
        TypedQuery<Cliente> query = this.entityManager.createQuery(
                "SELECT c FROM Cliente c WHERE c.correo = :correoVariable",
                Cliente.class);

        query.setParameter("correoVariable", correo);

        Cliente cliente = null;

        if (!query.getResultList().isEmpty()) {
            cliente = query.getResultList().get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public List<Cliente> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes",
                Cliente.class);

        return myQuery.getResultList();
    }

    @Override
    public Optional<Cliente> readByEmailNative(String correo) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes c WHERE c.clie_correo = :correo",
                Cliente.class);

        myQuery.setParameter("correo", correo);

        Cliente cliente = (Cliente) myQuery.getSingleResult();

        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByEmailNamed(String correo) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
                "Cliente.buscarPorCorreo", Cliente.class);

        miQuery.setParameter("correo", correo);

        Cliente cliente = null;

        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNameNamed(String nombre) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
                "Cliente.buscarPorNombre", Cliente.class);

        miQuery.setParameter("nombre", nombre);

        Cliente cliente = null;

        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByEmailNamedNative(String correo) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
                "Cliente.buscarPorCorreoNamedNative", Cliente.class);

        miQuery.setParameter("correo", correo);

        Cliente cliente = null;

        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNameNamedNative(String nombre) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
                "Cliente.buscarPorNombreNamedNative", Cliente.class);

        miQuery.setParameter("nombre", nombre);

        Cliente cliente = null;

        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(cliente);
    }

}