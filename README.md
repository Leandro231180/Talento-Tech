Gestión de Productos (CRUD Java)
Este proyecto es una aplicación de consola en Java para la gestión básica de productos, implementando las operaciones CRUD (Crear, Leer, Actualizar, Eliminar). Los datos de los productos se persisten en un archivo CSV.
Características
•	Crear Producto: Permite agregar nuevos productos con ID autoincremental, nombre, precio y cantidad.
•	Leer Productos: Muestra todos los productos registrados, ordenados por ID.
•	Editar Producto: Permite modificar el nombre, precio o cantidad de un producto existente buscando por su ID.
•	Eliminar Producto: Permite eliminar un producto buscando por su ID.
•	Buscar por Palabra Clave: Busca productos cuyo nombre contenga una palabra clave específica (mínimo 3 caracteres).
•	Buscar por ID: Permite encontrar y mostrar un producto específico usando su ID.
•	Persistencia de Datos: Utiliza un archivo CSV (productos.csv) para guardar y cargar los productos, asegurando que los datos no se pierdan al cerrar la aplicación.
•	Manejo de Errores: Incluye validaciones básicas para entradas de usuario (números, rangos, etc.).

Estructura del Proyecto
El proyecto está compuesto por las siguientes clases:
•	Main.java: La clase principal que contiene el método main, inicializa la aplicación y presenta el menú de opciones al usuario.
•	OperacionesCrud.java: Contiene la lógica principal de las operaciones CRUD, interactuando con la lista de productos y el CsvFileHandler.
•	Producto.java: Representa un producto con atributos como ID, nombre, precio y stock. Incluye métodos para convertir el objeto a/desde formato CSV.
•	CsvFileHandler.java: Se encarga de la lectura y escritura de productos en el archivo CSV (productos.csv).

Uso
Al ejecutar la aplicación, se presentará un menú interactivo en la consola:

Puedes seleccionar una opción ingresando el número correspondiente y presionando Enter.
•	1. Agregar Producto: Te pedirá el nombre, precio y cantidad del nuevo producto.
•	2. Ver Productos: Mostrará una lista de todos los productos almacenados.
•	3. Editar Producto: Solicitará el ID del producto a editar y luego te permitirá modificar sus atributos.
•	4. Eliminar Producto: Pedirá el ID del producto que deseas eliminar.
•	5. Buscar Productos por Palabra Clave: Te permitirá buscar productos por una parte de su nombre.
•	6. Buscar Producto por ID: Te mostrará los detalles de un producto específico.
•	0. Salir: Terminará la ejecución del programa.

Archivo productos.csv
La aplicación creará y gestionará un archivo llamado productos.csv en el mismo directorio donde se ejecuta el programa. Este archivo almacenará los datos de los productos en formato CSV (Comma Separated Values), con cada línea representando un producto y los campos separados por comas (ID, Nombre, Precio, Stock).


Requisitos
•	Java Development Kit (JDK) 8 o superior.
