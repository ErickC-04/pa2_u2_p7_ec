package ec.edu.ue.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.ue.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.ue.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {



    // Entityt manager es la interfaz q me permite interactuar desde mi repository
    // con mi base de datos
    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido); // hace el insert
    }

    @Override
    public Optional<Pedido> read(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public void update(Pedido pedido) {
        // TODO Auto-generated method stub
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> query2 = this.entityManager.createQuery(
                "SELECT p FROM Pedido p",
                Pedido.class);

        return query2.getResultList();
    }

    @Override
    public Optional<Pedido> readByNumber(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createQuery(
                "SELECT p FROM Pedido p WHERE p.numero = :numeroVariable",
                Pedido.class);
        query.setParameter("numeroVariable", numero);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
         return Optional.ofNullable(pedido);
    }


    @Override
    public List<Pedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos",
                Pedido.class);
        return myQuery.getResultList();
    }

    @Override
    public Optional<Pedido> readByNumberNative(String numero) {
        // TODO Auto-generated method stub
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM pedidos p WHERE p.pedd_numero = :numero",
                Pedido.class);
        myQuery.setParameter("numero", numero);
        Pedido pedido = (Pedido) myQuery.getSingleResult();
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        miQuery.setParameter("numero", numero);
         Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
         return Optional.ofNullable(pedido);
    }

        @Override
    public Optional<Pedido> readByProductoNamed(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
    miQuery.setParameter("producto", producto);
         Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
         return Optional.ofNullable(pedido);
    }

        @Override
        public Optional<Pedido> readByNumberNamedNative(String numero) {
          TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumeroNamedNative", Pedido.class);
             miQuery.setParameter("numero", numero);
             Pedido pedido = null;
             if (!miQuery.getResultList().isEmpty()) {
                 pedido = miQuery.getResultList().get(0);
             }
              return Optional.ofNullable(pedido);
        }

        @Override
        public Optional<Pedido> readByProductoNamedNative(String producto) {
            TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative", Pedido.class);
            miQuery.setParameter("producto", producto);
            Pedido pedido = null;
             if (!miQuery.getResultList().isEmpty()) {
                 pedido = miQuery.getResultList().get(0);
             }
              return Optional.ofNullable(pedido);
         
        }

        @Override
        public Optional<Pedido> readByNumberCriteria(String numeroParametro) {
            //1. Crear la clase que va a construir la consulta (el CriteriaBuilder)
            CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
            //2. definimos que me va a responder la consulta (el CriteriaQuery)
            CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);
            //3. definimos la tabla a la que vamos a consultar (el from)
            Root<Pedido> entidad=miQuery.from(Pedido.class);
            //4 definimos la condicion de la consulta ( el where )
            //cada condicion es un predicado que puede ser and() o or()
            Predicate condicion = miBuilder.equal(entidad.get("numero"), numeroParametro);
            //5. definimos la consulta final
            miQuery.select(entidad).where(condicion);
            //6. ejecutamos la consulta
            TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
              Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
         return Optional.ofNullable(pedido);
   
        }

        @Override
        public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo) {
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);
        Root<Pedido> entidad=miQuery.from(Pedido.class);
        // lo mismo hasta antes desde ahora ya es nuevo el dinamico
        List<Predicate> condiciones = new ArrayList<>();
        // condicion dde numero = numero 

        if (numero != null ){
            Predicate condicionNumero = miBuilder.equal(entidad.get("numero"), numero);
            condiciones.add(condicionNumero);
        }

        if (producto != null) {
            Predicate condicionProducto = miBuilder.like(entidad.get("producto"), "%" + producto + "%");
            condiciones.add(condicionProducto);
        }
      
        if(precioMinimo != null) {
        Predicate condicionPrecio = miBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo);
        condiciones.add(condicionPrecio);
        }
          miQuery.select(entidad).where(condiciones);

          TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
          return query.getResultList();
            
        }



}

