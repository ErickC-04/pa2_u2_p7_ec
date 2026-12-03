package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {

    public void create(Producto producto);

    public Optional<Producto> read(Integer id);

    public Optional<Producto> readByName(String nombre);

    public Optional<Producto> readByNameNamed(String nombre);

    public List<Producto> readAll();

    public Optional<Producto> readByNameNative(String nombre);

    public Optional<Producto> readByCategoryNamed(String categoria);

    public Optional<Producto> readByNameNamedNative(String nombre);

    public Optional<Producto> readByCategoryNamedNative(String categoria);

    public List<Producto> readAllNative();

    public void update(Producto producto);

    public void delete(Integer id);

}