import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvFileHandler {
    private static final String CSV_FILE = "productos.csv"; // Nombre del archivo .csv que se crea

    // Método para cargar productos del archivo CSV
    public List<Producto> loadProducts() {
        List<Producto> products = new ArrayList<>();
        File file = new File(CSV_FILE); //  File  comprueba la  existencia
        if (!file.exists() || file.length() == 0) { // Comprueba si el archivo no existe o está vacío
            System.out.println("El archivo CSV '" + CSV_FILE + "' no existe o está vacío. Se inicializará una lista nueva.");
            return products; // Devuelve una lista vacía si no hay archivo o está vacío
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Producto p = Producto.fromCsvString(line); // Usa el método estático de Producto
                if (p != null) { // Solo añade si el Producto se ingreso correctamente
                    products.add(p);
                }
            }
            System.out.println("Productos cargados exitosamente desde '" + CSV_FILE + "'. Total: " + products.size());
        } catch (IOException e) {
            System.err.println("Error al leer el archivo CSV '" + CSV_FILE + "': " + e.getMessage());
        }
        return products;
    }

    // Método para guardar una lista COMPLETA de productos en el archivo CSV.
    public void saveProducts(List<Producto> allProducts) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CSV_FILE))) {
            for (Producto p : allProducts) {
                bw.write(p.toCsvString());
                bw.newLine();
            }
            System.out.println("Productos guardados exitosamente en '" + CSV_FILE + "'. Total: " + allProducts.size());
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo CSV '" + CSV_FILE + "': " + e.getMessage());
        }
    }
}

