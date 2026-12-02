package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Categoria;

public interface CategoriaRepository {

    // create
    public void create(Categoria categoria);

    // read
    public Optional<Categoria> read(Integer id);

    public Optional<Categoria> readByName(String nombre);

    public List<Categoria> readAll();

    // update
    public void update(Categoria categoria);

    // delete
    public void delete(Integer id);

}