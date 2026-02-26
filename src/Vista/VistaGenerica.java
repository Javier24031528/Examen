package Vista;

import java.util.Scanner;

public class VistaGenerica {
    private static Scanner scanner = new Scanner(System.in);

    public void menuPrincipal() {
            System.out.println("\n===== SISTEMA DE INVENTARIO =====");
            System.out.println("1. Gestionar Productos");
            System.out.println("2. Gestionar Clientes");
            System.out.println("5. Guardar y Salir");
    }
    public void menuProductos() {
            System.out.println("\n----- GESTIÓN DE PRODUCTOS -----");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Modificar Producto");
            System.out.println("3. Eliminar Producto");
            System.out.println("4. Listar Productos");
            System.out.println("5. Buscar Producto");
            System.out.println("6. Volver al Menú Principal");

    }
    public void menuClientes() {
        System.out.println("\n----- GESTIÓN DE CLIENTES -----");
        System.out.println("1. Agregar Cliente");
        System.out.println("2. Modificar Cliente");
        System.out.println("3. Eliminar Cliente");
        System.out.println("4. Listar Clientes");
        System.out.println("5. Buscar Cliente");
        System.out.println("6. Volver al Menú Principal");
    }
    public void mostrarMensaje(String mensaje){

        System.out.println(mensaje);
    }

    public String leerDato(String mensajeSolicitud){
        System.out.println(mensajeSolicitud+ ": ");
        return scanner.nextLine();
    }

    public void mostrarResultados(Object resultado){
        System.out.println("-------------------------------");
        System.out.println("Resultado:\n " + resultado);
        System.out.println("-------------------------------");
    }
}
