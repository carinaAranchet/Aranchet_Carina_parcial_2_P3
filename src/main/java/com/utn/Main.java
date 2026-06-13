package com.utn;

import com.utn.entities.Categoria;
import com.utn.entities.Producto;
import com.utn.repository.CategoriaRepository;
import com.utn.repository.ProductoRepository;
import com.utn.util.JPAUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CategoriaRepository categoriaRepo = new CategoriaRepository();
    private static final ProductoRepository productoRepo = new ProductoRepository();

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Categorias");
            System.out.println("2. Productos");
            System.out.println("3. Reportes");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> menuCategorias();
                case 2 -> menuProductos();
                case 3 -> menuReportes();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);

        JPAUtil.close();
    }

    private static void menuCategorias() {
        int opcion;

        do {
            System.out.println("\n===== ABM CATEGORIAS =====");
            System.out.println("1. Alta");
            System.out.println("2. Modificacion");
            System.out.println("3. Baja logica");
            System.out.println("4. Listado");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> altaCategoria();
                case 2 -> modificarCategoria();
                case 3 -> bajaCategoria();
                case 4 -> listarCategorias();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);
    }

    private static void altaCategoria() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        if (nombre.isBlank()) {
            System.out.println("Error: el nombre no puede estar vacio.");
            return;
        }

        System.out.print("Descripcion: ");
        String descripcion = scanner.nextLine();

        Categoria categoria = Categoria.builder()
                .nombre(nombre)
                .descripcion(descripcion)
                .eliminado(false)
                .createdAt(LocalDateTime.now())
                .build();

        Categoria guardada = categoriaRepo.guardar(categoria);

        System.out.println("Categoria creada correctamente. ID generado: " + guardada.getId());
    }

    private static void modificarCategoria() {
        listarCategorias();

        System.out.print("Ingrese ID de la categoria a modificar: ");
        Long id = leerLong();

        Optional<Categoria> categoriaOpt = categoriaRepo.buscarPorId(id);

        if (categoriaOpt.isEmpty() || categoriaOpt.get().isEliminado()) {
            System.out.println("Error: categoria inexistente o dada de baja.");
            return;
        }

        Categoria categoria = categoriaOpt.get();

        System.out.println("Nombre actual: " + categoria.getNombre());
        System.out.print("Nuevo nombre (enter para conservar): ");
        String nuevoNombre = scanner.nextLine();

        System.out.println("Descripcion actual: " + categoria.getDescripcion());
        System.out.print("Nueva descripcion (enter para conservar): ");
        String nuevaDescripcion = scanner.nextLine();

        if (!nuevoNombre.isBlank()) {
            categoria.setNombre(nuevoNombre);
        }

        if (!nuevaDescripcion.isBlank()) {
            categoria.setDescripcion(nuevaDescripcion);
        }

        categoriaRepo.guardar(categoria);

        System.out.println("Categoria modificada correctamente.");
    }

    private static void bajaCategoria() {
        listarCategorias();

        System.out.print("Ingrese ID de la categoria a dar de baja: ");
        Long id = leerLong();

        Optional<Categoria> categoriaOpt = categoriaRepo.buscarPorId(id);

        if (categoriaOpt.isEmpty() || categoriaOpt.get().isEliminado()) {
            System.out.println("Error: categoria inexistente o ya dada de baja.");
            return;
        }

        String nombre = categoriaOpt.get().getNombre();

        boolean eliminado = categoriaRepo.eliminarLogico(id);

        if (eliminado) {
            System.out.println("Categoria dada de baja correctamente: " + nombre);
        } else {
            System.out.println("No se pudo dar de baja la categoria.");
        }
    }

    private static void listarCategorias() {
        List<Categoria> categorias = categoriaRepo.listarActivos();

        System.out.println("\n===== CATEGORIAS ACTIVAS =====");

        if (categorias.isEmpty()) {
            System.out.println("No hay categorias activas.");
            return;
        }

        for (Categoria c : categorias) {
            System.out.println("ID: " + c.getId()
                    + " | Nombre: " + c.getNombre()
                    + " | Descripcion: " + c.getDescripcion());
        }
    }

    private static void menuProductos() {
        int opcion;

        do {
            System.out.println("\n===== ABM PRODUCTOS =====");
            System.out.println("1. Alta");
            System.out.println("2. Modificacion");
            System.out.println("3. Baja logica");
            System.out.println("4. Listado");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> altaProducto();
                case 2 -> modificarProducto();
                case 3 -> bajaProducto();
                case 4 -> listarProductos();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);
    }

    private static void altaProducto() {
        List<Categoria> categorias = categoriaRepo.listarActivos();

        if (categorias.isEmpty()) {
            System.out.println("No hay categorias activas. No se puede crear un producto.");
            return;
        }

        listarCategorias();

        System.out.print("Seleccione ID de categoría: ");
        Long categoriaId = leerLong();

        Optional<Categoria> categoriaOpt = categoriaRepo.buscarPorId(categoriaId);

        if (categoriaOpt.isEmpty() || categoriaOpt.get().isEliminado()) {
            System.out.println("Error: categoria invalida.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        if (nombre.isBlank()) {
            System.out.println("Error: el nombre no puede estar vacío.");
            return;
        }

        System.out.print("Descripcion: ");
        String descripcion = scanner.nextLine();

        System.out.print("Precio: ");
        Double precio = leerDouble();

        if (precio <= 0) {
            System.out.println("Error: el precio debe ser mayor a 0.");
            return;
        }

        System.out.print("Stock: ");
        Integer stock = leerEntero();

        if (stock < 0) {
            System.out.println("Error: el stock no puede ser negativo.");
            return;
        }

        Producto producto = Producto.builder()
                .nombre(nombre)
                .descripcion(descripcion)
                .precio(precio)
                .stock(stock)
                .imagen("")
                .disponible(true)
                .categoria(categoriaOpt.get())
                .eliminado(false)
                .createdAt(LocalDateTime.now())
                .build();

        Producto guardado = productoRepo.guardar(producto);

        System.out.println("Producto creado correctamente. ID: "
                + guardado.getId()
                + " | Categoria: "
                + guardado.getCategoria().getNombre());
    }

    private static void modificarProducto() {
        listarProductos();

        System.out.print("Ingrese ID del producto a modificar: ");
        Long id = leerLong();

        Optional<Producto> productoOpt = productoRepo.buscarPorId(id);

        if (productoOpt.isEmpty() || productoOpt.get().isEliminado()) {
            System.out.println("Error: producto inexistente o dado de baja.");
            return;
        }

        Producto producto = productoOpt.get();

        System.out.println("Nombre actual: " + producto.getNombre());
        System.out.print("Nuevo nombre (enter para conservar): ");
        String nuevoNombre = scanner.nextLine();

        System.out.println("Precio actual: " + producto.getPrecio());
        System.out.print("Nuevo precio (enter para conservar): ");
        String nuevoPrecioTexto = scanner.nextLine();

        System.out.println("Stock actual: " + producto.getStock());
        System.out.print("Nuevo stock (enter para conservar): ");
        String nuevoStockTexto = scanner.nextLine();

        if (!nuevoNombre.isBlank()) {
            producto.setNombre(nuevoNombre);
        }

        if (!nuevoPrecioTexto.isBlank()) {
            Double nuevoPrecio = Double.parseDouble(nuevoPrecioTexto);

            if (nuevoPrecio <= 0) {
                System.out.println("Error: el precio debe ser mayor a 0.");
                return;
            }

            producto.setPrecio(nuevoPrecio);
        }

        if (!nuevoStockTexto.isBlank()) {
            Integer nuevoStock = Integer.parseInt(nuevoStockTexto);

            if (nuevoStock < 0) {
                System.out.println("Error: el stock no puede ser negativo.");
                return;
            }

            producto.setStock(nuevoStock);
        }

        productoRepo.guardar(producto);

        System.out.println("Producto modificado correctamente.");
    }

    private static void bajaProducto() {
        listarProductos();

        System.out.print("Ingrese ID del producto a dar de baja: ");
        Long id = leerLong();

        Optional<Producto> productoOpt = productoRepo.buscarPorId(id);

        if (productoOpt.isEmpty() || productoOpt.get().isEliminado()) {
            System.out.println("Error: producto inexistente o ya dado de baja.");
            return;
        }

        String nombre = productoOpt.get().getNombre();

        boolean eliminado = productoRepo.eliminarLogico(id);

        if (eliminado) {
            System.out.println("Producto dado de baja correctamente: " + nombre);
        } else {
            System.out.println("No se pudo dar de baja el producto.");
        }
    }

    private static void listarProductos() {
        List<Producto> productos = productoRepo.listarActivos();

        System.out.println("\n===== PRODUCTOS ACTIVOS =====");

        if (productos.isEmpty()) {
            System.out.println("No hay productos activos.");
            return;
        }

        for (Producto p : productos) {
            String categoriaNombre = p.getCategoria() != null
                    ? p.getCategoria().getNombre()
                    : "Sin categoria";

            System.out.println("ID: " + p.getId()
                    + " | Nombre: " + p.getNombre()
                    + " | Precio: " + p.getPrecio()
                    + " | Stock: " + p.getStock()
                    + " | Categoria: " + categoriaNombre);
        }
    }

    private static void menuReportes() {
        int opcion;

        do {
            System.out.println("\n===== REPORTES =====");
            System.out.println("1. Productos por categoria");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> productosPorCategoria();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción invalida.");
            }

        } while (opcion != 0);
    }

    private static void productosPorCategoria() {
        listarCategorias();

        System.out.print("Ingrese ID de categoría: ");
        Long categoriaId = leerLong();

        List<Producto> productos = productoRepo.buscarPorCategoria(categoriaId);

        System.out.println("\n===== PRODUCTOS POR CATEGORIA =====");

        if (productos.isEmpty()) {
            System.out.println("No hay productos activos para esa categoria.");
            return;
        }

        for (Producto p : productos) {
            System.out.println("ID: " + p.getId()
                    + " | Nombre: " + p.getNombre()
                    + " | Precio: " + p.getPrecio()
                    + " | Stock: " + p.getStock());
        }
    }

    private static int leerEntero() {
        try {
            int valor = Integer.parseInt(scanner.nextLine());
            return valor;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static Long leerLong() {
        try {
            return Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    private static Double leerDouble() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }
}