package ec.edu.ue.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pago;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class PagoRepositoryImpl implements PagoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pago pago) {
        this.entityManager.persist(pago);
    }

    @Override
    public Optional<Pago> read(Integer id) {
        Pago pago = this.entityManager.find(Pago.class, id);
        return Optional.ofNullable(pago);
    }

    @Override
    public void update(Pago pago) {
        this.entityManager.merge(pago);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pago> pago = this.read(id);
        pago.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Pago> readAll() {
        TypedQuery<Pago> query2 = this.entityManager.createQuery(
                "SELECT p FROM Pago p",
                Pago.class);

        return query2.getResultList();
    }

    @Override
    public Optional<Pago> readByOrderId(Integer pedidoId) {
        TypedQuery<Pago> query = this.entityManager.createQuery(
                "SELECT p FROM Pago p WHERE p.pedidoId = :pedidoIdVariable",
                Pago.class);

        query.setParameter("pedidoIdVariable", pedidoId);

        Pago pago = null;

        if (!query.getResultList().isEmpty()) {
            pago = query.getResultList().get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public List<Pago> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pagos",
                Pago.class);

        return myQuery.getResultList();
    }

    @Override
    public Optional<Pago> readByOrderIdNative(Integer pedidoId) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pagos p WHERE p.pago_pedido_id = :pedidoId",
                Pago.class);

        myQuery.setParameter("pedidoId", pedidoId);

        Pago pago = (Pago) myQuery.getSingleResult();

        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByOrderIdNamed(Integer pedidoId) {
        TypedQuery<Pago> miQuery = this.entityManager.createNamedQuery(
                "Pago.buscarPorPedidoId", Pago.class);

        miQuery.setParameter("pedidoId", pedidoId);

        Pago pago = null;

        if (!miQuery.getResultList().isEmpty()) {
            pago = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByPaymentMethodNamed(String metodoPago) {
        TypedQuery<Pago> miQuery = this.entityManager.createNamedQuery(
                "Pago.buscarPorMetodoPago", Pago.class);

        miQuery.setParameter("metodoPago", metodoPago);

        Pago pago = null;

        if (!miQuery.getResultList().isEmpty()) {
            pago = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByOrderIdNamedNative(Integer pedidoId) {
        TypedQuery<Pago> miQuery = this.entityManager.createNamedQuery(
                "Pago.buscarPorPedidoIdNamedNative", Pago.class);

        miQuery.setParameter("pedidoId", pedidoId);

        Pago pago = null;

        if (!miQuery.getResultList().isEmpty()) {
            pago = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByPaymentMethodNamedNative(String metodoPago) {
        TypedQuery<Pago> miQuery = this.entityManager.createNamedQuery(
                "Pago.buscarPorMetodoPagoNamedNative", Pago.class);

        miQuery.setParameter("metodoPago", metodoPago);

        Pago pago = null;

        if (!miQuery.getResultList().isEmpty()) {
            pago = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pago);
    }

}