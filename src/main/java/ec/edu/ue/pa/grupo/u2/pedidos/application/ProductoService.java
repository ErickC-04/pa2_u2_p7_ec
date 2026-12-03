package ec.edu.ue.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepository productoRepository;

    public void guardar(Producto producto) {
        this.productoRepository.create(producto);
    }

    public Optional<Producto> buscarPorId(Integer id) {
        return this.productoRepository.read(id);
    }

    public List<Producto> buscarTodo() {
        return this.productoRepository.readAll();
    }

    public List<Producto> buscarTodoNative() {
        return this.productoRepository.readAllNative();
    }

    public Optional<Producto> buscarPorNombre(String nombre) {
        return this.productoRepository.readByName(nombre);
    }

    public Optional<Producto> buscarPorNombreNative(String nombre) {
        return this.productoRepository.readByNameNative(nombre);
    }

    public void actualizar(Producto producto) {
        this.productoRepository.update(producto);
    }

    public void eliminar(Integer id) {
        this.productoRepository.delete(id);
    }

    public Optional<Producto> buscarPorNombreNamed(String nombre) {
        return this.productoRepository.readByNameNamed(nombre);
    }

    public Optional<Producto> buscarPorCategoriaNamed(String categoria) {
        return this.productoRepository.readByCategoryNamed(categoria);
    }

    public Optional<Producto> buscarPorNombreNamedNative(String nombre) {
        return this.productoRepository.readByNameNamedNative(nombre);
    }

    public Optional<Producto> buscarPorCategoriaNamedNative(String categoria) {
        return this.productoRepository.readByCategoryNamedNative(categoria);
    }

}