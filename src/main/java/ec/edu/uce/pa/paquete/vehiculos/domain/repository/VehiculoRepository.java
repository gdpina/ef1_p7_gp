package ec.edu.uce.pa.paquete.vehiculos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.vehiculos.domain.model.Vehiculo;

public interface VehiculoRepository {

    public void created(Vehiculo vehiculo);

    public Optional<Vehiculo> read(Integer id);

    public void update(Vehiculo vehiculo);

    public void delete(Integer id);

    public Optional<Vehiculo> readByPlaca(String placa);

    public List<Vehiculo> readByPrecioMayor(Double precio);

    public List<Vehiculo> readAllFiltros(String marca,String placa,Integer anioMinimo,Double precioMaximo);
    
}
