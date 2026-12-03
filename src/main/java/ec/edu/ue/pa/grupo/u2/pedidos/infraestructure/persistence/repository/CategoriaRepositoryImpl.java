package ec.edu.ue.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Categoria;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.CategoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class CategoriaRepositoryImpl implements CategoriaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Categoria categoria) {
        this.entityManager.persist(categoria);
    }

    @Override
    public Optional<Categoria> read(Integer id) {
        Categoria categoria = this.entityManager.find(Categoria.class, id);
        return Optional.ofNullable(categoria);
    }

    @Override
    public void update(Categoria categoria) {
        this.entityManager.merge(categoria);
    }

    @Override
    public void delete(Integer id) {
        Optional<Categoria> categoria = this.read(id);
        categoria.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Categoria> readAll() {
        TypedQuery<Categoria> query2 = this.entityManager.createQuery(
                "SELECT c FROM Categoria c",
                Categoria.class);

        return query2.getResultList();
    }

    @Override
    public Optional<Categoria> readByName(String nombre) {
        TypedQuery<Categoria> query = this.entityManager.createQuery(
                "SELECT c FROM Categoria c WHERE c.nombre = :nombreVariable",
                Categoria.class);

        query.setParameter("nombreVariable", nombre);

        Categoria categoria = null;

        if (!query.getResultList().isEmpty()) {
            categoria = query.getResultList().get(0);
        }

        return Optional.ofNullable(categoria);
    }

    @Override
    public List<Categoria> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM categorias",
                Categoria.class);

        return myQuery.getResultList();
    }

    @Override
    public Optional<Categoria> readByNameNative(String nombre) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM categorias c WHERE c.cate_nombre = :nombre",
                Categoria.class);

        myQuery.setParameter("nombre", nombre);

        Categoria categoria = (Categoria) myQuery.getSingleResult();

        return Optional.ofNullable(categoria);
    }

    @Override
    public Optional<Categoria> readByNameNamed(String nombre) {
        TypedQuery<Categoria> miQuery = this.entityManager.createNamedQuery(
                "Categoria.buscarPorNombre", Categoria.class);

        miQuery.setParameter("nombre", nombre);

        Categoria categoria = null;

        if (!miQuery.getResultList().isEmpty()) {
            categoria = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(categoria);
    }

    @Override
    public Optional<Categoria> readByTypeNamed(String tipo) {
        TypedQuery<Categoria> miQuery = this.entityManager.createNamedQuery(
                "Categoria.buscarPorTipo", Categoria.class);

        miQuery.setParameter("tipo", tipo);

        Categoria categoria = null;

        if (!miQuery.getResultList().isEmpty()) {
            categoria = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(categoria);
    }

    @Override
    public Optional<Categoria> readByNameNamedNative(String nombre) {
        TypedQuery<Categoria> miQuery = this.entityManager.createNamedQuery(
                "Categoria.buscarPorNombreNamedNative", Categoria.class);

        miQuery.setParameter("nombre", nombre);

        Categoria categoria = null;

        if (!miQuery.getResultList().isEmpty()) {
            categoria = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(categoria);
    }

    @Override
    public Optional<Categoria> readByTypeNamedNative(String tipo) {
        TypedQuery<Categoria> miQuery = this.entityManager.createNamedQuery(
                "Categoria.buscarPorTipoNamedNative", Categoria.class);

        miQuery.setParameter("tipo", tipo);

        Categoria categoria = null;

        if (!miQuery.getResultList().isEmpty()) {
            categoria = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(categoria);
    }

}