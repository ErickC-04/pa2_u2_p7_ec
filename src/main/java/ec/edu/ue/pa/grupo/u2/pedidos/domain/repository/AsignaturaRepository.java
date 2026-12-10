package ec.edu.ue.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Asignatura;

public interface AsignaturaRepository {

    //CRUD
    public void create (Asignatura Asignatura);
    public Optional <Asignatura > read (Integer id) ;
    public void update (Asignatura asignatura) ;
    public void delete (Integer id) ;

    // RESOLVER LAS CONSULTAS 
    public List <Asignatura> readByNivel (Integer nivel) ;
    public List <Asignatura> readByNombre (String nombre ) ;
    public List <Asignatura> readAll();
    

}
