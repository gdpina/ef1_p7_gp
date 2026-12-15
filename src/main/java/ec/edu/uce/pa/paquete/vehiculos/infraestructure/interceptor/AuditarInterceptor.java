package ec.edu.uce.pa.paquete.vehiculos.infraestructure.interceptor;

import java.time.LocalDateTime;

import ec.edu.uce.pa.paquete.vehiculos.domain.model.Auditoria;
import ec.edu.uce.pa.paquete.vehiculos.domain.repository.AuditoriaRepository;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
@Priority(Interceptor.Priority.APPLICATION)
public class AuditarInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object invocar(InvocationContext context) throws Exception{

        String nombreMetodo = context.getMethod().getName();
        Long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        Long fin = System.currentTimeMillis();
        Long tiempoEjecucion = fin - inicio;

        System.out.println("Nombre MEtodo: " + nombreMetodo + "Tiempo ejecucion: " + tiempoEjecucion + "ms");
       
        Auditoria audi = new Auditoria();
        audi.setNombreMEtodo(nombreMetodo);
        audi.setTiempoEjecuion(tiempoEjecucion);
        audi.setFechaEjecucion(LocalDateTime.now());
        this.auditoriaRepository.created(audi);
        
        return resultado;
    }


}
