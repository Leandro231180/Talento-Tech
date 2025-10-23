import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OperacionesCrud crud = new OperacionesCrud(scanner);
        int opcion;
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Ver Productos");
            System.out.println("3. Editar Producto");
            System.out.println("4. Eliminar Producto");
            System.out.println("5. Buscar Productos por Palabra Clave");
            System.out.println("6. Buscar Producto por ID");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1: // Crea Producto
                        crud.agregarItem();
                        break;
                    case 2: // Muestra todos los productos
                        crud.leerItems();
                        break;
                    case 3: // Edita un producto
                        crud.editarItem();
                        break;
                    case 4: // Elimina un producto
                        crud.borrarItem();
                        break;
                    case 5: //Busca producto por palabra
                        crud.buscarItemsPorPalabra();
                        break;
                    case 6: // Buscar por ID
                        crud.buscarItemPorId();
                        break;
                    case 0: // Salir
                        System.out.println("Saliendo del programa.");
                        break;
                    default: // Para opciones numéricas fuera del rango 0-6
                        System.out.println("Opción no válida. Por favor, ingrese una opción del menú.");

                        opcion = -1; // Cualquier fuera de la opción válida del menú.
                }
            } catch (NumberFormatException e) {
                // Se ejecuta si el usuario NO ingresa un número
                System.out.println("Entrada inválida. Por favor, ingrese un NÚMERO entero para la opción.");

                opcion = -1;
            }

        } while (opcion != 0); // El bucle continúa mientras la opción NO sea 0 (Salir)

        scanner.close();
    }
}