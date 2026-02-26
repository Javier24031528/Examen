import Controlador.*;
import Vista.*;
import Modelo.*;

public class Main {
    public static void main (String[] args){
        VistaGenerica vista = new VistaGenerica();
        ModelosProducto modeloP = new ModelosProducto();
        ModeloClientes modeloC = new ModeloClientes();
        ControladorMenus menu = new ControladorMenus(vista, modeloP, modeloC);
        menu.lazarMenuPrincipal();

    }
}
