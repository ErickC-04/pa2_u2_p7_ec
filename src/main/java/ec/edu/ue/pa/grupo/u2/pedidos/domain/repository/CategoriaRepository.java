package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Categoria;

public interface CategoriaRepository {

    public void create(Categoria categoria);

    public Optional<Categoria> read(Integer id);

    public Optional<Categoria> readByName(String nombre);

    public Optional<Categoria> readByNameNamed(String nombre);

    public List<Categoria> readAll();

    public Optional<Categoria> readByNameNative(String nombre);

    public Optional<Categoria> readByTypeNamed(String tipo);

    public Optional<Categoria> readByNameNamedNative(String nombre);

    public Optional<Categoria> readByTypeNamedNative(String tipo);

    public List<Categoria> readAllNative();

    public void update(Categoria categoria);

    public void delete(Integer id);

}