package ec.edu.uce.pa.paquete.vehiculos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.pa.paquete.vehiculos.domain.repository.VehiculoRepository;
import ec.edu.uce.pa.paquete.vehiculos.infraestructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    @Auditar
    public void guardar(Vehiculo vehiculo) {
        this.vehiculoRepository.created(vehiculo);
    }

    @Auditar
    public Optional<Vehiculo> buscarPorId(Integer Id) {
        return this.vehiculoRepository.read(Id);
    }

    @Auditar
    public void actualizar(Vehiculo vehiculo) {
        this.vehiculoRepository.update(vehiculo);
    }

    @Auditar
    public void eliminar(Integer id) {
        this.vehiculoRepository.delete(id);
    }

    public Optional<Vehiculo> buscarByPlaca(String placa) {
       return this.vehiculoRepository.readByPlaca(placa);
    }

    
    public List<Vehiculo> buscarPrecioMayor(Double precio) {
        return this.vehiculoRepository.readByPrecioMayor(precio);
    }

    public List<Vehiculo> buscarTodoCriteria(String marca,String placa,Integer anioMinimo,Double precioMaximo) {
        return this.vehiculoRepository.readAllFiltros(marca, placa, anioMinimo, precioMaximo);
    }
    
}
