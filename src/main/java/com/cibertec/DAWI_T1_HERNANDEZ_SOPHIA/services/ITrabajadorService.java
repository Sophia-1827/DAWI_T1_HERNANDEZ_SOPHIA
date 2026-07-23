package com.cibertec.DAWI_T1_HERNANDEZ_SOPHIA.services;

import com.cibertec.DAWI_T1_HERNANDEZ_SOPHIA.models.Trabajador;

import java.util.List;

public interface ITrabajadorService {

    List<Trabajador> getAllTrabajadores();
    List<Trabajador> buscarTrabajadores(String textoBusqueda);
    Trabajador getTrabajadorById(Integer id);
    Trabajador saveTrabajador(Trabajador trabajador);
    Trabajador updateTrabajador(Integer id, Trabajador trabajadorActualizado);
    void deleteTrabajador(Integer id);
}
