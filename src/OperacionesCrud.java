
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class OperacionesCrud {
    private List<Producto> productos;
    private CsvFileHandler csvFileHandler;
    private Scanner scanner;
    private int nextId;

    public OperacionesCrud (Scanner scanner) {
        this.scanner = scanner;
        this.csvFileHandler = new CsvFileHandler();
        this.productos = csvFileHandler.loadProducts();
        this.nextId = determineNextId();
        System.out.println("DEBUG: Siguiente ID inicial disponible: " + nextId);
    }

    private int determineNextId() {
        if (productos.isEmpty()) {
            return 1;
        }
        int maxId = 0;
        for (Producto p : productos) {
            if (p.getId() > maxId) {
                maxId = p.getId();
            }
        }
        return maxId + 1;
    }

    public void agregarItem() {
        System.out.println("\n--- Agregar Nuevo Producto ---");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        double precio = -1;
        while (precio < 0) {
            System.out.print("Precio: ");
            try {
                precio = Double.parseDouble(scanner.nextLine());
                if (precio < 0) {
                    System.out.println("El precio no puede ser negativo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número para el precio.");
            }
        }

        int cantidad = -1;
        while (cantidad < 0) {
            System.out.print("Cantidad: ");
            try {
                cantidad = Integer.parseInt(scanner.nextLine());
                if (cantidad < 0) {
                    System.out.println("La cantidad no puede ser negativa.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero para la cantidad.");
            }
        }

        Producto nuevoProducto = new Producto(nextId, nombre, precio, cantidad);
        productos.add(nuevoProducto);
        csvFileHandler.saveProducts(productos);
        System.out.println("Producto agregado con éxito: " + nuevoProducto);

        nextId = determineNextId();
        System.out.println("DEBUG: Siguiente ID después de agregar: " + nextId);
    }

    public void leerItems() {
        System.out.println("\n--- Lista de Productos ---");
        this.productos = csvFileHandler.loadProducts();

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        productos.sort(Comparator.comparingInt(Producto::getId));
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public void editarItem() {
        System.out.println("\n--- Editar Producto ---");
        System.out.print("Ingrese el ID del producto a editar: ");
        try {
            int idEditar = Integer.parseInt(scanner.nextLine());
            Producto productoEncontrado = findProductoById(idEditar);

            if (productoEncontrado != null) {
                System.out.println("Producto actual: " + productoEncontrado);

                System.out.print("Nuevo nombre (dejar en blanco para no cambiar): ");
                String nuevoNombre = scanner.nextLine();
                if (!nuevoNombre.trim().isEmpty()) {
                    productoEncontrado.setNombre(nuevoNombre);
                }

                double nuevoPrecio = -1;
                System.out.print("Nuevo precio (dejar en blanco para no cambiar): ");
                String precioStr = scanner.nextLine();
                if (!precioStr.trim().isEmpty()) {
                    try {
                        nuevoPrecio = Double.parseDouble(precioStr);
                        if (nuevoPrecio >= 0) {
                            productoEncontrado.setPrecio(nuevoPrecio);
                        } else {
                            System.out.println("El precio no puede ser negativo. Se mantiene el anterior.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida para precio. Se mantiene el anterior.");
                    }
                }

                int nuevaCantidad = -1;
                System.out.print("Nueva cantidad (dejar en blanco para no cambiar): ");
                String cantidadStr = scanner.nextLine();
                if (!cantidadStr.trim().isEmpty()) {
                    try {
                        nuevaCantidad = Integer.parseInt(cantidadStr);
                        if (nuevaCantidad >= 0) {
                            productoEncontrado.setCantidad(nuevaCantidad);
                        } else {
                            System.out.println("La cantidad no puede ser negativa. Se mantiene la anterior.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida para cantidad. Se mantiene la anterior.");
                    }
                }

                csvFileHandler.saveProducts(productos);
                System.out.println("Producto editado con éxito: " + productoEncontrado);
            } else {
                System.out.println("Producto con ID " + idEditar + " no encontrado.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido. Por favor, ingrese un número entero.");
        }
    }

    public void borrarItem() {
        System.out.println("\n--- Eliminar Producto ---");
        System.out.print("Ingrese el ID del producto a eliminar: ");
        try {
            int idEliminar = Integer.parseInt(scanner.nextLine());
            Producto productoEncontrado = findProductoById(idEliminar);

            if (productoEncontrado != null) {
                productos.remove(productoEncontrado);
                csvFileHandler.saveProducts(productos);
                System.out.println("Producto con ID " + idEliminar + " eliminado con éxito.");
                nextId = determineNextId();
                System.out.println("DEBUG: Siguiente ID después de eliminar: " + nextId);
            } else {
                System.out.println("Producto con ID " + idEliminar + " no encontrado.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido. Por favor, ingrese un número entero.");
        }
    }

    // Buscar producto por ID (usado por editar y borrar)
    public Producto findProductoById(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void buscarItemsPorPalabra() {
        System.out.println("\n--- Buscar Productos por Palabra Clave ---");
        this.productos = csvFileHandler.loadProducts();

        System.out.print("Ingrese la palabra clave (mínimo 3 caracteres): ");
        String palabraClave = scanner.nextLine().trim();

        if (palabraClave.length() < 3) {
            System.out.println("La palabra clave debe tener al menos 3 caracteres.");
            return;
        }

        String palabraClaveLower = palabraClave.toLowerCase();

        List<Producto> resultados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getNombre().toLowerCase().contains(palabraClaveLower)) {
                resultados.add(p);
            }
        }

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos que coincidan con la palabra clave '" + palabraClave + "'.");
        } else {
            System.out.println("\n--- Resultados de la Búsqueda ---");
            resultados.sort(Comparator.comparingInt(Producto::getId));
            for (Producto p : resultados) {
                System.out.println(p);
            }
        }
    }

    //  Buscar producto por ID
    public void buscarItemPorId() {
        System.out.println("\n--- Buscar Producto por ID ---");
        // Siempre recarga para buscar sobre la información más reciente del archivo
        this.productos = csvFileHandler.loadProducts();

        System.out.print("Ingrese el ID del producto a buscar: ");
        try {
            int idBuscar = Integer.parseInt(scanner.nextLine());
            Producto productoEncontrado = findProductoById(idBuscar); // Utiliza el helper existente

            if (productoEncontrado != null) {
                System.out.println("\n--- Producto Encontrado ---");
                System.out.println(productoEncontrado);
            } else {
                System.out.println("Producto con ID " + idBuscar + " no encontrado.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido. Por favor, ingrese un número entero.");
        }
    }


    public List<Producto> getProductos() {
        return productos;
    }
}
