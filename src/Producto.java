import java.util.Locale; // Importar Locale

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int stock;

    // Constructor
    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; } // Getter para stock

    // Setters (necesarios para editar)
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setCantidad(int stock) { this.stock = stock; } // Asumiendo que 'cantidad' es 'stock'

    // Método para convertir un Producto a String en formato CSV
    // ¡CORRECCIÓN AQUÍ! Usamos Locale.US para asegurar el punto decimal.
    public String toCsvString() {
        return id + "," + nombre + "," + String.format(Locale.US, "%.2f", precio) + "," + stock;
    }

    // Método estático para crear un Producto desde una línea CSV
    // Este método ya parsea Double.parseDouble, que por defecto espera el punto como decimal.
    public static Producto fromCsvString(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length == 4) {
            try {
                int id = Integer.parseInt(parts[0].trim());
                String nombre = parts[1].trim();
                // Double.parseDouble() por defecto espera el punto como separador decimal.
                double precio = Double.parseDouble(parts[2].trim());
                int stock = Integer.parseInt(parts[3].trim());
                return new Producto(id, nombre, precio, stock);
            } catch (NumberFormatException e) {
                System.err.println("Error de formato numérico al leer línea CSV. Asegúrese de que los decimales usan '.' y no ','. Línea: '" + csvLine + "' - Error: " + e.getMessage());
                return null;
            } catch (ArrayIndexOutOfBoundsException e) {
                System.err.println("Error: No hay suficientes partes en la línea CSV: '" + csvLine + "'");
                return null;
            }
        }
        System.err.println("Formato de línea CSV incorrecto (se esperaban 4 campos: ID, Nombre, Precio, Stock). Línea: '" + csvLine + "'");
        return null;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nombre: " + nombre + ", Precio: " + String.format(Locale.US, "%.2f", precio) + ", Stock: " + stock;
    }
}
