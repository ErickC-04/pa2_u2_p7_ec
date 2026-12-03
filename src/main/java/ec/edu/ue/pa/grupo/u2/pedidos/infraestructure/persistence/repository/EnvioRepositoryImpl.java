package ec.edu.ue.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Envio;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class EnvioRepositoryImpl implements EnvioRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Envio envio) {
        this.entityManager.persist(envio);
    }

    @Override
    public Optional<Envio> read(Integer id) {
        Envio envio = this.entityManager.find(Envio.class, id);
        return Optional.ofNullable(envio);
    }

    @Override
    public void update(Envio envio) {
        this.entityManager.merge(envio);
    }

    @Override
    public void delete(Integer id) {
        Optional<Envio> envio = this.read(id);
        envio.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Envio> readAll() {
        TypedQuery<Envio> query2 = this.entityManager.createQuery(
                "SELECT e FROM Envio e",
                Envio.class);

        return query2.getResultList();
    }

    @Override
    public Optional<Envio> readByOrderId(Integer pedidoId) {
        TypedQuery<Envio> query = this.entityManager.createQuery(
                "SELECT e FROM Envio e WHERE e.pedidoId = :pedidoIdVariable",
                Envio.class);

        query.setParameter("pedidoIdVariable", pedidoId);

        Envio envio = null;

        if (!query.getResultList().isEmpty()) {
            envio = query.getResultList().get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public List<Envio> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM envios",
                Envio.class);

        return myQuery.getResultList();
    }

    @Override
    public Optional<Envio> readByOrderIdNative(Integer pedidoId) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM envios e WHERE e.envi_pedido_id = :pedidoId",
                Envio.class);

        myQuery.setParameter("pedidoId", pedidoId);

        Envio envio = (Envio) myQuery.getSingleResult();

        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByOrderIdNamed(Integer pedidoId) {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery(
                "Envio.buscarPorPedidoId", Envio.class);

        miQuery.setParameter("pedidoId", pedidoId);

        Envio envio = null;

        if (!miQuery.getResultList().isEmpty()) {
            envio = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByCityNamed(String ciudad) {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery(
                "Envio.buscarPorCiudad", Envio.class);

        miQuery.setParameter("ciudad", ciudad);

        Envio envio = null;

        if (!miQuery.getResultList().isEmpty()) {
            envio = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByOrderIdNamedNative(Integer pedidoId) {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery(
                "Envio.buscarPorPedidoIdNamedNative", Envio.class);

        miQuery.setParameter("pedidoId", pedidoId);

        Envio envio = null;

        if (!miQuery.getResultList().isEmpty()) {
            envio = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByCityNamedNative(String ciudad) {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery(
                "Envio.buscarPorCiudadNamedNative", Envio.class);

        miQuery.setParameter("ciudad", ciudad);

        Envio envio = null;

        if (!miQuery.getResultList().isEmpty()) {
            envio = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(envio);
    }

}