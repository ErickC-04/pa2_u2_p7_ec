package ec.edu.ue.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pago;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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

        return null;
    }

    @Override
    public Optional<Pago> readByOrderId(Integer pedidoId) {
        TypedQuery<Pago> query = this.entityManager.createQuery(
                "SELECT p FROM Pago p WHERE p.pedidoId = :pedidoIdVariable",
                Pago.class);

        query.setParameter("pedidoIdVariable", pedidoId);
        return query.getResultStream().findFirst();
    }

}