package ec.edu.ue.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Asignatura;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AsignaturaService {


    @Inject
    private AsignaturaRepository asignaturaRepository ;
    
    public void guardar(Asignatura asignatura) {
        this.asignaturaRepository.create(asignatura);
    }
    public Optional <Asignatura > buscarPorId(Integer id) {
        return this.asignaturaRepository.read(id);
    }
    public void actualizar (Asignatura asignatura) {
        this.asignaturaRepository.update(asignatura);

    }
    public void eliminar (Integer id ) {
        this.asignaturaRepository.delete(id);
    }
    public List <Asignatura > buscarPorNivel(Integer nivel) {
        return this.asignaturaRepository.readByNivel(nivel) ;

    }
    public List <Asignatura > buscarPorNombre( String nombre) {
        return this.asignaturaRepository.readByNombre(nombre);

    }
    public List <Asignatura > buscarTodo() {
        return this.asignaturaRepository.readAll();
    } 



}
