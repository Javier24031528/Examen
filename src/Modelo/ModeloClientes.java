package Modelo;

public class ModeloClientes implements ModeloGenerico<String, Integer>{
    static void agregarCliente() {
        if (totalClientes >= 50) {
            System.out.println("No se pueden agregar más clientes. Límite alcanzado.");
            return;
        }

        System.out.println("\n--- AGREGAR NUEVO CLIENTE ---");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();

        System.out.print("Saldo inicial: ");
        double saldo = scanner.nextDouble();
        scanner.nextLine(); // Consumir el salto de línea

        clientesNombres[totalClientes] = nombre;
        clientesEmails[totalClientes] = email;
        clientesTelefonos[totalClientes] = telefono;
        clientesSaldos[totalClientes] = saldo;

        totalClientes++;

        System.out.println("Cliente agregado con éxito.");
    }

    static void modificarCliente() {
        System.out.println("\n--- MODIFICAR CLIENTE ---");
        System.out.print("Ingrese el número de cliente a modificar (1-" + totalClientes + "): ");
        int indice = scanner.nextInt() - 1;
        scanner.nextLine(); // Consumir el salto de línea

        if (indice < 0 || indice >= totalClientes) {
            System.out.println("Número de cliente no válido.");
            return;
        }

        System.out.println("Cliente encontrado: " + clientesNombres[indice]);
        System.out.println("Ingrese los nuevos datos (deje en blanco para mantener el valor actual):");

        System.out.print("Nombre [" + clientesNombres[indice] + "]: ");
        String nombre = scanner.nextLine();
        if (!nombre.isEmpty()) {
            clientesNombres[indice] = nombre;
        }

        System.out.print("Email [" + clientesEmails[indice] + "]: ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) {
            clientesEmails[indice] = email;
        }

        System.out.print("Teléfono [" + clientesTelefonos[indice] + "]: ");
        String telefono = scanner.nextLine();
        if (!telefono.isEmpty()) {
            clientesTelefonos[indice] = telefono;
        }

        System.out.print("Saldo [" + clientesSaldos[indice] + "]: ");
        String saldoStr = scanner.nextLine();
        if (!saldoStr.isEmpty()) {
            clientesSaldos[indice] = Double.parseDouble(saldoStr);
        }

        System.out.println("Cliente modificado con éxito.");
    }

    static void eliminarCliente() {
        System.out.println("\n--- ELIMINAR CLIENTE ---");
        System.out.print("Ingrese el número de cliente a eliminar (1-" + totalClientes + "): ");
        int indice = scanner.nextInt() - 1;
        scanner.nextLine(); // Consumir el salto de línea

        if (indice < 0 || indice >= totalClientes) {
            System.out.println("Número de cliente no válido.");
            return;
        }

        System.out.println("Cliente encontrado: " + clientesNombres[indice]);
        System.out.print("¿Está seguro que desea eliminar este cliente? (S/N): ");
        String confirmacion = scanner.nextLine();

        if (confirmacion.equalsIgnoreCase("S")) {
            // Verificar si el cliente tiene ventas asociadas
            boolean tieneVentas = false;
            for (int i = 0; i < totalVentas; i++) {
                if (ventasClientes[i] == indice) {
                    tieneVentas = true;
                    break;
                }
            }

            if (tieneVentas) {
                System.out.println("No se puede eliminar el cliente porque tiene ventas asociadas.");
                return;
            }

            // Desplazar los elementos
            for (int i = indice; i < totalClientes - 1; i++) {
                clientesNombres[i] = clientesNombres[i + 1];
                clientesEmails[i] = clientesEmails[i + 1];
                clientesTelefonos[i] = clientesTelefonos[i + 1];
                clientesSaldos[i] = clientesSaldos[i + 1];
            }

            totalClientes--;
            System.out.println("Cliente eliminado con éxito.");

            // Actualizar índices de clientes en ventas
            for (int i = 0; i < totalVentas; i++) {
                if (ventasClientes[i] > indice) {
                    ventasClientes[i]--;
                }
            }
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    static void listarClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ---");
        System.out.println("ID\tNombre\t\t\tEmail\t\t\tTeléfono\tSaldo");
        System.out.println("--------------------------------------------------------------------------------");

        for (int i = 0; i < totalClientes; i++) {
            System.out.printf("%-3d %-20s %-20s %-15s $%.2f\n",
                    (i + 1), clientesNombres[i], clientesEmails[i], clientesTelefonos[i], clientesSaldos[i]);
        }

        if (totalClientes == 0) {
            System.out.println("No hay clientes registrados.");
        }
    }

    static void buscarCliente() {
        System.out.println("\n--- BUSCAR CLIENTE ---");
        System.out.println("1. Buscar por Nombre");
        System.out.println("2. Buscar por Email");
        System.out.print("Seleccione una opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        switch (opcion) {
            case 1:
                System.out.print("Ingrese el nombre a buscar: ");
                String nombre = scanner.nextLine().toLowerCase();

                boolean encontradoNombre = false;
                for (int i = 0; i < totalClientes; i++) {
                    if (clientesNombres[i].toLowerCase().contains(nombre)) {
                        mostrarDetalleCliente(i);
                        encontradoNombre = true;
                    }
                }

                if (!encontradoNombre) {
                    System.out.println("No se encontraron clientes con ese nombre.");
                }
                break;

            case 2:
                System.out.print("Ingrese el email a buscar: ");
                String email = scanner.nextLine().toLowerCase();

                boolean encontradoEmail = false;
                for (int i = 0; i < totalClientes; i++) {
                    if (clientesEmails[i].toLowerCase().contains(email)) {
                        mostrarDetalleCliente(i);
                        encontradoEmail = true;
                    }
                }

                if (!encontradoEmail) {
                    System.out.println("No se encontraron clientes con ese email.");
                }
                break;

            default:
                System.out.println("Opción no válida.");
        }
    }

    static void mostrarDetalleCliente(int indice) {
        System.out.println("\nDetalle del Cliente:");
        System.out.println("ID: " + (indice + 1));
        System.out.println("Nombre: " + clientesNombres[indice]);
        System.out.println("Email: " + clientesEmails[indice]);
        System.out.println("Teléfono: " + clientesTelefonos[indice]);
        System.out.println("Saldo: $" + clientesSaldos[indice]);
    }

}
}
