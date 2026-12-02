package ec.edu.ue.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Envio;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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

        return null;
    }

    @Override
    public Optional<Envio> readByOrderId(Integer pedidoId) {
        TypedQuery<Envio> query = this.entityManager.createQuery(
                "SELECT e FROM Envio e WHERE e.pedidoId = :pedidoIdVariable",
                Envio.class);

        query.setParameter("pedidoIdVariable", pedidoId);
        return query.getResultStream().findFirst();
    }

}