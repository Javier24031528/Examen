package Controlador;
import Vista.*;
import Modelo.*;

public class ControladorMenus {
    private VistaGenerica vista;
    private ModelosProducto modeloP;
    private ModeloClientes modeloC;

    public ControladorMenus(VistaGenerica vista, ModelosProducto modeloP, ModeloClientes modeloC) {
        this.vista = vista;
        this.modeloP = modeloP;
        this.modeloC = modeloC;
    }

    public void lazarMenuPrincipal() {
        boolean continuar = true;

        while (continuar) {
            vista.menuPrincipal();
            String opcion = vista.leerDato("Seleccione una opcion");
            switch (opcion) {
                case 1:
                    menuProductos();
                    break;
                case 2:
                    menuClientes();
                    break;
                case 5: ;
                    continuar = true;
                    System.out.println("¡Gracias por usar el sistema!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    public void menuProductos(){
        boolean volver = false;
        while(!volver) {
            vista.menuProductos();
            String opcion = vista.leerDato("Seleccione una opcion");
            switch (opcion) {
                case 1:
                    modeloP.agregarProducto();
                    break;
                case 2:
                    modeloP.modificarProducto();
                    break;
                case 3:
                    modeloP.eliminarProducto();
                    break;
                case 4:
                    modeloP.listarProductos();
                    break;
                case 5:
                    modeloP.buscarProducto();
                    break;
                case 6:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }
    public void menuClientes(){
        boolean volver = false;
        while(!volver) {
            vista.menuClientes();
            String opcion = vista.leerDato("Seleccione una opcion");
            switch (opcion) {
                case 1:
                    modeloC.agregarCliente();
                    break;
                case 2:
                    modeloC.modificarCliente();
                    break;
                case 3:
                    modeloC.eliminarCliente();
                    break;
                case 4:
                    modeloC.listarClientes();
                    break;
                case 5:
                    modeloC.buscarCliente();
                    break;
                case 6:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

}
