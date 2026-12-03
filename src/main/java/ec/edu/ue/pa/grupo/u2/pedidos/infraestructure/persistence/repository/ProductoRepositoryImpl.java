package ec.edu.ue.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Producto producto) {
        this.entityManager.persist(producto);
    }

    @Override
    public Optional<Producto> read(Integer id) {
        Producto producto = this.entityManager.find(Producto.class, id);
        return Optional.ofNullable(producto);
    }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        Optional<Producto> producto = this.read(id);
        producto.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Producto> readAll() {
        TypedQuery<Producto> query2 = this.entityManager.createQuery(
                "SELECT p FROM Producto p",
                Producto.class);

        return query2.getResultList();
    }

    @Override
    public Optional<Producto> readByName(String nombre) {
        TypedQuery<Producto> query = this.entityManager.createQuery(
                "SELECT p FROM Producto p WHERE p.nombre = :nombreVariable",
                Producto.class);

        query.setParameter("nombreVariable", nombre);

        Producto producto = null;

        if (!query.getResultList().isEmpty()) {
            producto = query.getResultList().get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public List<Producto> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos",
                Producto.class);

        return myQuery.getResultList();
    }

    @Override
    public Optional<Producto> readByNameNative(String nombre) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos p WHERE p.prod_nombre = :nombre",
                Producto.class);

        myQuery.setParameter("nombre", nombre);

        Producto producto = (Producto) myQuery.getSingleResult();

        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByNameNamed(String nombre) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery(
                "Producto.buscarPorNombre", Producto.class);

        miQuery.setParameter("nombre", nombre);

        Producto producto = null;

        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByCategoryNamed(String categoria) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery(
                "Producto.buscarPorCategoria", Producto.class);

        miQuery.setParameter("categoria", categoria);

        Producto producto = null;

        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByNameNamedNative(String nombre) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery(
                "Producto.buscarPorNombreNamedNative", Producto.class);

        miQuery.setParameter("nombre", nombre);

        Producto producto = null;

        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByCategoryNamedNative(String categoria) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery(
                "Producto.buscarPorCategoriaNamedNative", Producto.class);

        miQuery.setParameter("categoria", categoria);

        Producto producto = null;

        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(producto);
    }

}