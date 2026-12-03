package ec.edu.ue.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Categoria;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.CategoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CategoriaService {

    @Inject
    private CategoriaRepository categoriaRepository;

    public void guardar(Categoria categoria) {
        this.categoriaRepository.create(categoria);
    }

    public Optional<Categoria> buscarPorId(Integer id) {
        return this.categoriaRepository.read(id);
    }

    public List<Categoria> buscarTodo() {
        return this.categoriaRepository.readAll();
    }

    public List<Categoria> buscarTodoNative() {
        return this.categoriaRepository.readAllNative();
    }

    public Optional<Categoria> buscarPorNombre(String nombre) {
        return this.categoriaRepository.readByName(nombre);
    }

    public Optional<Categoria> buscarPorNombreNative(String nombre) {
        return this.categoriaRepository.readByNameNative(nombre);
    }

    public void actualizar(Categoria categoria) {
        this.categoriaRepository.update(categoria);
    }

    public void eliminar(Integer id) {
        this.categoriaRepository.delete(id);
    }

    public Optional<Categoria> buscarPorNombreNamed(String nombre) {
        return this.categoriaRepository.readByNameNamed(nombre);
    }

    public Optional<Categoria> buscarPorTipoNamed(String tipo) {
        return this.categoriaRepository.readByTypeNamed(tipo);
    }

    public Optional<Categoria> buscarPorNombreNamedNative(String nombre) {
        return this.categoriaRepository.readByNameNamedNative(nombre);
    }

    public Optional<Categoria> buscarPorTipoNamedNative(String tipo) {
        return this.categoriaRepository.readByTypeNamedNative(tipo);
    }

}