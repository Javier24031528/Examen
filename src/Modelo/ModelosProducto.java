package Modelo;

public class ModelosProducto implements ModeloGenerico<String, Void> {
    static void agregarProducto() {
        if (totalProductos >= 100) {
            System.out.println("No se pueden agregar más productos. Límite alcanzado.");
            return;
        }

        System.out.println("\n--- AGREGAR NUEVO PRODUCTO ---");

        System.out.print("Código: ");
        String codigo = scanner.nextLine();

        // Verificar si el código ya existe
        for (int i = 0; i < totalProductos; i++) {
            if (codigos[i].equals(codigo)) {
                System.out.println("Error: El código ya existe. No se puede agregar el producto.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        scanner.nextLine(); // Consumir el salto de línea

        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();

        System.out.print("Fecha de Vencimiento (DD/MM/YYYY) o N/A: ");
        String fechaVencimiento = scanner.nextLine();

        codigos[totalProductos] = codigo;
        nombres[totalProductos] = nombre;
        precios[totalProductos] = precio;
        cantidades[totalProductos] = cantidad;
        categorias[totalProductos] = categoria;
        fechasVencimiento[totalProductos] = fechaVencimiento;

        totalProductos++;

        System.out.println("Producto agregado con éxito.");
    }

    static void modificarProducto() {
        System.out.println("\n--- MODIFICAR PRODUCTO ---");
        System.out.print("Ingrese el código del producto a modificar: ");
        String codigo = scanner.nextLine();

        int indice = -1;
        for (int i = 0; i < totalProductos; i++) {
            if (codigos[i].equals(codigo)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.println("Producto encontrado: " + nombres[indice]);
        System.out.println("Ingrese los nuevos datos (deje en blanco para mantener el valor actual):");

        System.out.print("Nombre [" + nombres[indice] + "]: ");
        String nombre = scanner.nextLine();
        if (!nombre.isEmpty()) {
            nombres[indice] = nombre;
        }

        System.out.print("Precio [" + precios[indice] + "]: ");
        String precioStr = scanner.nextLine();
        if (!precioStr.isEmpty()) {
            precios[indice] = Double.parseDouble(precioStr);
        }

        System.out.print("Cantidad [" + cantidades[indice] + "]: ");
        String cantidadStr = scanner.nextLine();
        if (!cantidadStr.isEmpty()) {
            cantidades[indice] = Integer.parseInt(cantidadStr);
        }

        System.out.print("Categoría [" + categorias[indice] + "]: ");
        String categoria = scanner.nextLine();
        if (!categoria.isEmpty()) {
            categorias[indice] = categoria;
        }

        System.out.print("Fecha de Vencimiento [" + fechasVencimiento[indice] + "]: ");
        String fechaVencimiento = scanner.nextLine();
        if (!fechaVencimiento.isEmpty()) {
            fechasVencimiento[indice] = fechaVencimiento;
        }

        System.out.println("Producto modificado con éxito.");
    }

    static void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");
        System.out.print("Ingrese el código del producto a eliminar: ");
        String codigo = scanner.nextLine();

        int indice = -1;
        for (int i = 0; i < totalProductos; i++) {
            if (codigos[i].equals(codigo)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.println("Producto encontrado: " + nombres[indice]);
        System.out.print("¿Está seguro que desea eliminar este producto? (S/N): ");
        String confirmacion = scanner.nextLine();

        if (confirmacion.equalsIgnoreCase("S")) {
            // Desplazar los elementos
            for (int i = indice; i < totalProductos - 1; i++) {
                codigos[i] = codigos[i + 1];
                nombres[i] = nombres[i + 1];
                precios[i] = precios[i + 1];
                cantidades[i] = cantidades[i + 1];
                categorias[i] = categorias[i + 1];
                fechasVencimiento[i] = fechasVencimiento[i + 1];
            }

            totalProductos--;
            System.out.println("Producto eliminado con éxito.");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    static void listarProductos() {
        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        System.out.println("Código\tNombre\t\t\tPrecio\tCantidad\tCategoría\tVencimiento");
        System.out.println("--------------------------------------------------------------------------------");

        for (int i = 0; i < totalProductos; i++) {
            System.out.printf("%-7s %-20s %.2f\t%-10d %-15s %s\n",
                    codigos[i], nombres[i], precios[i], cantidades[i], categorias[i], fechasVencimiento[i]);
        }

        if (totalProductos == 0) {
            System.out.println("No hay productos registrados.");
        }
    }

    static void buscarProducto() {
        System.out.println("\n--- BUSCAR PRODUCTO ---");
        System.out.println("1. Buscar por Código");
        System.out.println("2. Buscar por Nombre");
        System.out.print("Seleccione una opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        switch (opcion) {
            case 1:
                System.out.print("Ingrese el código a buscar: ");
                String codigo = scanner.nextLine();

                boolean encontrado = false;
                for (int i = 0; i < totalProductos; i++) {
                    if (codigos[i].equals(codigo)) {
                        mostrarDetalleProducto(i);
                        encontrado = true;
                        break;
                    }
                }

                if (!encontrado) {
                    System.out.println("Producto no encontrado.");
                }
                break;

            case 2:
                System.out.print("Ingrese el nombre a buscar: ");
                String nombre = scanner.nextLine().toLowerCase();

                boolean encontradoNombre = false;
                for (int i = 0; i < totalProductos; i++) {
                    if (nombres[i].toLowerCase().contains(nombre)) {
                        mostrarDetalleProducto(i);
                        encontradoNombre = true;
                    }
                }

                if (!encontradoNombre) {
                    System.out.println("No se encontraron productos con ese nombre.");
                }
                break;

            default:
                System.out.println("Opción no válida.");
        }
    }

    static void mostrarDetalleProducto(int indice) {
        System.out.println("\nDetalle del Producto:");
        System.out.println("Código: " + codigos[indice]);
        System.out.println("Nombre: " + nombres[indice]);
        System.out.println("Precio: $" + precios[indice]);
        System.out.println("Cantidad en stock: " + cantidades[indice]);
        System.out.println("Categoría: " + categorias[indice]);
        System.out.println("Fecha de Vencimiento: " + fechasVencimiento[indice]);
    }

}
