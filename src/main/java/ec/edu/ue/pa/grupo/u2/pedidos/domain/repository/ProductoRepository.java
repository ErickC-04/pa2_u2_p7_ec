package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {

    // create
    public void create(Producto producto);

    // read
    public Optional<Producto> read(Integer id);

    public Optional<Producto> readByName(String nombre);

    public List<Producto> readAll();

    // update
    public void update(Producto producto);

    // delete
    public void delete(Integer id);

}