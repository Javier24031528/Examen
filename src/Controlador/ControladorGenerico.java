package Controlador;
import Vista.VistaGenerica;
import Modelo.*;

import Vista.VistaGenerica;

public class ControladorGenerico <T, R>{
    private VistaGenerica vista;
    private ModeloGenerico<T, R> operacion;

    public ControladorGenerico(VistaGenerica vista, ModeloGenerico<T, R> operacion){
        this.vista = vista;
        this.operacion = operacion;
    }
}
