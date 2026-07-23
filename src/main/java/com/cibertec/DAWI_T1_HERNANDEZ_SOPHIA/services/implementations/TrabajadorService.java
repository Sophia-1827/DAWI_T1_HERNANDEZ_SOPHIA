package com.cibertec.DAWI_T1_HERNANDEZ_SOPHIA.services.implementations;

import com.cibertec.DAWI_T1_HERNANDEZ_SOPHIA.models.Trabajador;
import com.cibertec.DAWI_T1_HERNANDEZ_SOPHIA.services.ITrabajadorService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

// @Service le indica a Spring q esta clase es un componente de la capa de servicio, para que la registre
// en su contenedor y pueda inyectarla donde se pida la interfaz ITrabajadorService.
@Service
public class TrabajadorService implements ITrabajadorService {

    private final List<Trabajador> trabajadores = new ArrayList<>();
    private final AtomicInteger contadorId = new AtomicInteger(0);

    @PostConstruct
    public void inicializarTrabajadoresDePrueba() {
        registrarTrabajadorDePrueba("Sophia", "Hernandez", "Analista de Sistemas", 3500.0, "Activo");
        registrarTrabajadorDePrueba("Carlos", "Ramirez", "Desarrollador Backend", 4200.0, "Activo");
        registrarTrabajadorDePrueba("Maria", "Torres", "Disenadora UX", 3000.0, "Inactivo");
        registrarTrabajadorDePrueba("Jose", "Flores", "Analista de Calidad", 2800.0, "Activo");
        registrarTrabajadorDePrueba("Lucia", "Vargas", "Gerente de Proyecto", 5500.0, "Inactivo");
    }

    private void registrarTrabajadorDePrueba(String nombres, String apellidos, String cargo, Double salario, String estado) {
        Trabajador trabajador = Trabajador.builder()
                .id(contadorId.incrementAndGet())
                .nombres(nombres)
                .apellidos(apellidos)
                .cargo(cargo)
                .salario(salario)
                .estado(estado)
                .build();
        trabajadores.add(trabajador);
    }

    @Override
    public List<Trabajador> getAllTrabajadores() {
        return trabajadores;
    }

    // Buscar
    @Override
    public List<Trabajador> buscarTrabajadores(String textoBusqueda) {
        if (textoBusqueda == null || textoBusqueda.isBlank()) {
            return trabajadores;
        }
        // Se pasa todo a minusculas para que la busqueda no distinga de mayusculas y minunsculas
        String texto = textoBusqueda.toLowerCase();
        List<Trabajador> trabajadoresEncontrados = new ArrayList<>();
        for (Trabajador trabajador : trabajadores) {
            boolean coincideNombre = trabajador.getNombres().toLowerCase().contains(texto);
            boolean coincideApellido = trabajador.getApellidos().toLowerCase().contains(texto);
            boolean coincideCargo = trabajador.getCargo().toLowerCase().contains(texto);
            if (coincideNombre || coincideApellido || coincideCargo) {
                trabajadoresEncontrados.add(trabajador);
            }
        }
        return trabajadoresEncontrados;
    }

    @Override
    public Trabajador getTrabajadorById(Integer id) {
        for (Trabajador trabajador : trabajadores) {
            if (trabajador.getId().equals(id)) {
                return trabajador;
            }
        }
        return null;
    }

    // Este metodo es el unico lugar donde se le asigna el id, con el contador
    @Override
    public Trabajador saveTrabajador(Trabajador trabajador) {
        trabajador.setId(contadorId.incrementAndGet());
        trabajadores.add(trabajador);
        return trabajador;
    }

    @Override
    public Trabajador updateTrabajador(Integer id, Trabajador trabajadorActualizado) {
        Trabajador trabajador = getTrabajadorById(id);
        if (trabajador != null) {
            trabajador.setNombres(trabajadorActualizado.getNombres());
            trabajador.setApellidos(trabajadorActualizado.getApellidos());
            trabajador.setCargo(trabajadorActualizado.getCargo());
            trabajador.setSalario(trabajadorActualizado.getSalario());
            trabajador.setEstado(trabajadorActualizado.getEstado());
        }
        return trabajador;
    }

    @Override
    public void deleteTrabajador(Integer id) {
        trabajadores.removeIf(trabajador -> trabajador.getId().equals(id));
    }
}