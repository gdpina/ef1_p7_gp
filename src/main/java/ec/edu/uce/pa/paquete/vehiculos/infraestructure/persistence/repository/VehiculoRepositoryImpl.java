package ec.edu.uce.pa.paquete.vehiculos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.pa.paquete.vehiculos.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class VehiculoRepositoryImpl implements VehiculoRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public void created(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Optional<Vehiculo> read(Integer id) {
        Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, id);
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void delete(Integer id) {
       Optional<Vehiculo> vehiculo = this.read(id);
       vehiculo.ifPresent(this.entityManager::remove);

    }

    @Override
    public Optional<Vehiculo> readByPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class);
        query.setParameter("placa", placa);
        Vehiculo vehiculo = null;
        if (!query.getResultList().isEmpty()) {
            vehiculo = query.getResultList().get(0);
        }
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public List<Vehiculo> readByPrecioMayor(Double precio) {
        TypedQuery<Vehiculo> query = this.entityManager.createNativeQuery("SELECT * FROM vehiculos v WHERE v.vehi_precio > :precio",Vehiculo.class);
         query.setParameter("precio", precio);
         return query.getResultList();
    }

    @Override
    public List<Vehiculo> readAllFiltros(String marca, String placa, Integer anioMinimo, Double precioMaximo) {
    
    // 1. Creamos la clase que va a construir la consulta
    CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

    // 2. Definir qué me va a responder la consulta
    CriteriaQuery<Vehiculo> myQuery = myBuilder.createQuery(Vehiculo.class);

    // 3. Definimos la entidad a la que vamos a consultar
    Root<Vehiculo> entidad = myQuery.from(Vehiculo.class);

    // 4. Creamos la lista de condiciones
    List<Predicate> condiciones = new ArrayList<>();

    if (marca != null) {
        // marca = marca
        Predicate condicionMarca = myBuilder.equal(entidad.get("marca"), marca);
        condiciones.add(condicionMarca);
    }

    if (placa != null) {
        // placa LIKE %placa%
        Predicate condicionPlaca = myBuilder.like(entidad.get("placa"), "%" + placa + "%");
        condiciones.add(condicionPlaca);
    }

    if (anioMinimo != null) {
        // anioFabricacion >= anioMinimo
        Predicate condicionAnio = myBuilder.greaterThanOrEqualTo(entidad.<Integer>get("anioFabricacion"),anioMinimo);
        condiciones.add(condicionAnio);
    }

    if (precioMaximo != null) {
        // precio <= precioMaximo
        Predicate condicionPrecio = myBuilder.lessThanOrEqualTo(entidad.<Double>get("precio"), precioMaximo);
        condiciones.add(condicionPrecio);
    }

    // 5. Definimos el SELECT y las condiciones
    myQuery.select(entidad);

    if (!condiciones.isEmpty()) {
        myQuery.where(condiciones.toArray(new Predicate[0]));
    }

    // 6. Ejecutamos la consulta
    TypedQuery<Vehiculo> query =
            this.entityManager.createQuery(myQuery);

    return query.getResultList();
}


}
