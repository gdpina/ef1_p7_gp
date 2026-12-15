package ec.edu.uce.pa.paquete;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.vehiculos.application.VehiculoService;
import ec.edu.uce.pa.paquete.vehiculos.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private VehiculoService vehiculoService;


    public static void main(String[] args) {
        Quarkus.run(Main.class,args);
    }

    @Override
    public int run(String... args) throws Exception {
        
        //INSERTAR
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca("PDF-001");
        vehiculo.setMarca("Chevrolet");
        vehiculo.setPrecio(30000.00);
        vehiculo.setAnioFabricacion("2005");
        vehiculo.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(vehiculo);

        Vehiculo vehiculo2 = new Vehiculo();
        vehiculo2.setPlaca("PDD-002");
        vehiculo2.setMarca("Chevrolet");
        vehiculo2.setPrecio(35000.00);
        vehiculo2.setAnioFabricacion("2007");
        vehiculo2.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(vehiculo2);

        Vehiculo vehiculo3 = new Vehiculo();
        vehiculo3.setPlaca("PDD-003");
        vehiculo3.setMarca("Kia");
        vehiculo3.setPrecio(25000.00);
        vehiculo3.setAnioFabricacion("2023");
        vehiculo3.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(vehiculo3);

        //BUSCAR
        Optional<Vehiculo> pedd1 = this.vehiculoService.buscarPorId(1);
        if (pedd1.isPresent()) {
            System.out.println("Vehiculo encontrado: " + pedd1.get());
        } else {
            System.out.println("Vehiculo no encontrado...");
        }

        //ACTUALIZAR
        vehiculo.setPrecio(35.00);
        this.vehiculoService.actualizar(vehiculo);
        System.out.println("Vehiculo actualizado: " + vehiculo.getPrecio());

        //ELIMINAR
        this.vehiculoService.eliminar(3);
        System.out.println("Vehiculo eliminado...");

        //BUSCAR VEHICULO POR SU PLACA
        //EXISTENTE
        Optional<Vehiculo> pedd2 = this.vehiculoService.buscarByPlaca("PDF-001");
        if (pedd2.isPresent()) {
            System.out.println("Vehiculo encontrado: " + pedd2.get());
        } else {
            System.out.println("Vehiculo no encontrado...");
        }

        //NO EXISTENTE
        Optional<Vehiculo> pedd3 = this.vehiculoService.buscarByPlaca("PDE-001");
        if (pedd3.isPresent()) {
            System.out.println("Vehiculo encontrado: " + pedd3.get());
        } else {
            System.out.println("Vehiculo no encontrado...");
        }

        //VEHICULOS CUYO PRECIO SEA SUPERIOR
        List<Vehiculo> pedd4 = this.vehiculoService.buscarPrecioMayor(25000.00);
        pedd4.forEach(System.out::println);


        //CRITERIA
        List<Vehiculo> vehiculos1 = this.vehiculoService.buscarTodoCriteria("Chevrolet", null, null, null);
        System.out.println("Vehiculos por marca: " + vehiculos1);
        
        List<Vehiculo> vehiculos2 = this.vehiculoService.buscarTodoCriteria("Chevrolet", "PDD-002", 2007, null);
        System.out.println("Vehiculos con varios filtros: " + vehiculos2);

        List<Vehiculo> vehiculos3 = this.vehiculoService.buscarTodoCriteria(null, null, null, null);
        System.out.println("Todos los vehiculos: " + vehiculos3);

        
        return 0;

    }

    
}
