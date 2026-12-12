/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pixelpointproject;

/**
 *
 * @author sebas
 */
import java.util.Scanner;
import java.time.LocalDate;

public class PixelPointProject {
    static Scanner sc = new Scanner(System.in);
    // Arreglos del inventario
    static String[] nombres = new String[50];
    static String[] plataformas = new String[50];
    static double[] precios = new double[50];
    static double[] tarifas = new double[50];
    static int[] cantidades = new int[50];
    static int totalJuegos = 0;

    // Datos de ventas
    static int[] juegoVenta = new int[200];
    static int[] unidadesVenta = new int[200];
    static double[] montoVenta = new double[200];
    static LocalDate[] fechaVenta = new LocalDate[200];
    static int totalVentas = 0;

    // Datos de alquileres
    static int[] juegoAlquiler = new int[200];
    static String[] clientes = new String[200];
    static int[] diasAlquiler = new int[200];
    static double[] montoAlquiler = new double[200];
    static LocalDate[] fechaAlquiler = new LocalDate[200];
    static LocalDate[] fechaLimite = new LocalDate[200];
    static LocalDate[] fechaDevolucion = new LocalDate[200];
    static boolean[] activo = new boolean[200];
    static int totalAlquileres = 0;

    public static void main(String[] args) {
        int opcion = 0;
        do {
            System.out.println("\n==============================");
            System.out.println("          PIXELPOINT");
            System.out.println("     SISTEMA DE VIDEOJUEGOS");
            System.out.println("==============================");
            System.out.println("1. Registro y control de videojuegos");
            System.out.println("2. Compras y ventas");
            System.out.println("3. Alquiler de videojuegos");
            System.out.println("4. Salir");
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1:
                    menuInventario();
                    break;
                case 2:
                    menuVentas();
                    break;
                case 3:
                    menuAlquileres();
                    break;
                case 4:
                    System.out.println("Gracias por utilizar PixelPoint");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }//Fin Switch
        } while (opcion != 4);
        sc.close();
    }//Fin Main

    // Validacion de datos
    static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.println("Ingrese un numero entero");
            sc.nextLine();
            System.out.print(mensaje);
        }
        int numero = sc.nextInt();
        sc.nextLine();
        return numero;
    }

    static double leerDecimal(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextDouble()) {
            System.out.println("Ingrese un numero valido");
            sc.nextLine();
            System.out.print(mensaje);
        }
        double numero = sc.nextDouble();
        sc.nextLine();
        return numero;
    }

    static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        String texto = sc.nextLine().trim();
        while (texto.isEmpty()) {
            System.out.println("El dato no puede quedar vacio");
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
        }
        return texto;
    }

    static double leerPrecio(String mensaje) {
        double precio = leerDecimal(mensaje);
        while (precio <= 0 || !Double.isFinite(precio)) {
            System.out.println("El precio debe ser positivo y finito");
            precio = leerDecimal(mensaje);
        }
        return precio;
    }

    static void menuInventario() {
        int opcion = 0;
        do {
            System.out.println("\n=== INVENTARIO ===");
            System.out.println("1. Registrar videojuego");
            System.out.println("2. Mostrar videojuegos");
            System.out.println("3. Buscar videojuego");
            System.out.println("4. Actualizar precios");
            System.out.println("5. Agregar existencias");
            System.out.println("6. Regresar");
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1:
                    registrarVideojuego();
                    break;
                case 2:
                    mostrarVideojuegos();
                    break;
                case 3:
                    buscarVideojuego();
                    break;
                case 4:
                    actualizarPrecio();
                    break;
                case 5:
                    agregarExistencias();
                    break;
                case 6:
                    System.out.println("Regresando al menu principal");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (opcion != 6);
    }

    static void registrarVideojuego() {
        System.out.println("\n=== REGISTRO DE VIDEOJUEGOS ===");
        if (totalJuegos == nombres.length) {
            System.out.println("El inventario esta lleno");
            return;
        }
        String nombre = leerTexto("Nombre: ");
        String plataforma = leerTexto("Plataforma: ");
        // Revisar si ya existe el juego
        for (int i = 0; i < totalJuegos; i++) {
            if (nombres[i].equalsIgnoreCase(nombre) && plataformas[i].equalsIgnoreCase(plataforma)) {
                System.out.println("Este videojuego ya esta registrado");
                return;
            }
        }
        double precio = leerPrecio("Precio de venta L. ");
        double tarifa = leerPrecio("Precio de alquiler por dia L. ");
        int cantidad = leerEntero("Cantidad disponible: ");
        while (cantidad < 0) {
            System.out.println("La cantidad no puede ser negativa");
            cantidad = leerEntero("Cantidad disponible: ");
        }
        nombres[totalJuegos] = nombre;
        plataformas[totalJuegos] = plataforma;
        precios[totalJuegos] = precio;
        tarifas[totalJuegos] = tarifa;
        cantidades[totalJuegos] = cantidad;
        totalJuegos++;
        System.out.println("Videojuego registrado correctamente");
    }

    static void mostrarVideojuegos() {
        System.out.println("\n=== VIDEOJUEGOS REGISTRADOS ===");
        if (totalJuegos == 0) {
            System.out.println("No hay videojuegos registrados");
        } else {
            for (int i = 0; i < totalJuegos; i++) {
                mostrarDatos(i);
            }
            System.out.printf("Total de titulos: %d%n", totalJuegos);
        }
    }

    static void mostrarDatos(int i) {
        System.out.println("------------------------------");
        System.out.printf("Codigo: %d%n", i + 1);
        System.out.println("Nombre: " + nombres[i]);
        System.out.println("Plataforma: " + plataformas[i]);
        System.out.printf("Precio de venta: L. %.2f%n", precios[i]);
        System.out.printf("Alquiler por dia: L. %.2f%n", tarifas[i]);
        System.out.printf("Unidades disponibles: %d%n", cantidades[i]);
        if (cantidades[i] == 0) {
            System.out.println("Estado: Agotado");
        } else {
            System.out.println("Estado: Disponible");
        }
    }

    static void buscarVideojuego() {
        if (totalJuegos == 0) {
            System.out.println("No hay videojuegos registrados");
            return;
        }
        String nombre = leerTexto("Nombre a buscar: ");
        int encontrados = 0;
        for (int i = 0; i < totalJuegos; i++) {
            if (nombres[i].equalsIgnoreCase(nombre)) {
                mostrarDatos(i);
                encontrados++;
            }
        }
        if (encontrados == 0) {
            System.out.println("No se encontro el videojuego");
        }
    }

    // Restamos 1 al codigo para obtener la posicion
    static int seleccionarJuego() {
        if (totalJuegos == 0) {
            System.out.println("No hay videojuegos registrados");
            return -1;
        }
        for (int i = 0; i < totalJuegos; i++) {
            System.out.printf("%d. %s (%s) - %d unidades%n", i + 1, nombres[i], plataformas[i], cantidades[i]);
        }
        int codigo = leerEntero("Codigo del videojuego (0 para cancelar): ");
        if (codigo == 0) {
            return -1;
        }
        if (codigo < 1 || codigo > totalJuegos) {
            System.out.println("Codigo invalido");
            return -1;
        }
        return codigo - 1;
    }

    static void actualizarPrecio() {
        int i = seleccionarJuego();
        if (i == -1) {
            return;
        }
        mostrarDatos(i);
        double precio = leerPrecio("Nuevo precio de venta L. ");
        double tarifa = leerPrecio("Nueva tarifa diaria L. ");
        precios[i] = precio;
        tarifas[i] = tarifa;
        System.out.println("Precios actualizados");
    }

    static void agregarExistencias() {
        int i = seleccionarJuego();
        if (i == -1) {
            return;
        }
        int cantidad = leerEntero("Unidades a agregar: ");
        if (cantidad <= 0 || cantidad > Integer.MAX_VALUE - cantidades[i]) {
            System.out.println("Cantidad invalida");
        } else {
            cantidades[i] += cantidad;
            System.out.printf("Existencias actuales: %d%n", cantidades[i]);
        }
    }

    static void menuVentas() {
        int opcion = 0;
        do {
            System.out.println("\n=== COMPRAS Y VENTAS ===");
            System.out.println("1. Realizar venta");
            System.out.println("2. Historial de ventas");
            System.out.println("3. Total de ingresos por ventas");
            System.out.println("4. Regresar");
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1:
                    realizarVenta();
                    break;
                case 2:
                    historialVentas();
                    break;
                case 3:
                    totalIngresos();
                    break;
                case 4:
                    System.out.println("Regresando al menu principal");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (opcion != 4);
    }

    static void realizarVenta() {
        System.out.println("\n=== NUEVA VENTA ===");
        if (totalVentas == juegoVenta.length) {
            System.out.println("Historial de ventas lleno");
            return;
        }
        int i = seleccionarJuego();
        if (i == -1) {
            return;
        }
        if (cantidades[i] == 0) {
            System.out.println("Videojuego agotado");
            return;
        }
        int cantidad = leerEntero("Cantidad a comprar: ");
        if (cantidad <= 0 || cantidad > cantidades[i]) {
            System.out.println("Cantidad invalida o existencias insuficientes");
            return;
        }
        double total = precios[i] * cantidad;
        if (!Double.isFinite(total)) {
            System.out.println("Monto fuera de rango");
            return;
        }
        System.out.println("Videojuego: " + nombres[i]);
        System.out.printf("Precio unitario: L. %.2f%n", precios[i]);
        System.out.printf("Cantidad: %d%n", cantidad);
        System.out.printf("Total a pagar: L. %.2f%n", total);
        int respuesta = leerEntero("Confirmar venta (1 = Si, otro = No): ");
        if (respuesta == 1) {
            // Guardar los datos de la venta
            juegoVenta[totalVentas] = i;
            unidadesVenta[totalVentas] = cantidad;
            montoVenta[totalVentas] = total;
            fechaVenta[totalVentas] = LocalDate.now();
            cantidades[i] -= cantidad;
            totalVentas++;
            System.out.println("Venta realizada correctamente");
            System.out.printf("Numero de venta: %d%n", totalVentas);
        } else {
            System.out.println("Venta cancelada");
        }
    }

    static void historialVentas() {
        System.out.println("\n=== HISTORIAL DE VENTAS ===");
        if (totalVentas == 0) {
            System.out.println("No hay ventas registradas");
        } else {
            for (int i = 0; i < totalVentas; i++) {
                int juego = juegoVenta[i];
                System.out.println("------------------------------");
                System.out.printf("Venta numero: %d%n", i + 1);
                System.out.println("Fecha: " + fechaVenta[i]);
                System.out.println("Videojuego: " + nombres[juego]);
                System.out.println("Plataforma: " + plataformas[juego]);
                System.out.printf("Unidades: %d%n", unidadesVenta[i]);
                System.out.printf("Total: L. %.2f%n", montoVenta[i]);
            }
        }
    }

    static void totalIngresos() {
        double ingresos = 0;
        long unidades = 0;
        for (int i = 0; i < totalVentas; i++) {
            ingresos += montoVenta[i];
            unidades += unidadesVenta[i];
        }
        System.out.println("\n=== RESUMEN DE VENTAS ===");
        System.out.printf("Ventas realizadas: %d%n", totalVentas);
        System.out.printf("Unidades vendidas: %d%n", unidades);
        System.out.printf("Ingresos: L. %.2f%n", ingresos);
    }

    static void menuAlquileres() {
        int opcion = 0;
        do {
            System.out.println("\n=== ALQUILER DE VIDEOJUEGOS ===");
            System.out.println("1. Alquilar videojuego");
            System.out.println("2. Devolver videojuego");
            System.out.println("3. Mostrar alquileres activos");
            System.out.println("4. Historial de alquileres");
            System.out.println("5. Regresar");
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1:
                    alquilarVideojuego();
                    break;
                case 2:
                    devolverVideojuego();
                    break;
                case 3:
                    mostrarAlquileres();
                    break;
                case 4:
                    historialAlquileres();
                    break;
                case 5:
                    System.out.println("Regresando al menu principal");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (opcion != 5);
    }

    static void alquilarVideojuego() {
        System.out.println("\n=== NUEVO ALQUILER ===");
        if (totalAlquileres == juegoAlquiler.length) {
            System.out.println("Historial de alquileres lleno");
            return;
        }
        int i = seleccionarJuego();
        if (i == -1) {
            return;
        }
        if (cantidades[i] == 0) {
            System.out.println("No hay unidades disponibles");
            return;
        }
        String cliente = leerTexto("Nombre del cliente: ");
        int dias = leerEntero("Dias de alquiler: ");
        while (dias <= 0) {
            System.out.println("Debe alquilar al menos un dia");
            dias = leerEntero("Dias de alquiler: ");
        }
        double total = tarifas[i] * dias;
        if (!Double.isFinite(total)) {
            System.out.println("Monto fuera de rango");
            return;
        }
        // Fecha de entrega del juego
        LocalDate hoy = LocalDate.now();
        LocalDate limite = hoy.plusDays(dias);
        System.out.println("Cliente: " + cliente);
        System.out.println("Videojuego: " + nombres[i]);
        System.out.printf("Tarifa diaria: L. %.2f%n", tarifas[i]);
        System.out.printf("Total a pagar: L. %.2f%n", total);
        System.out.println("Fecha de alquiler: " + hoy);
        System.out.println("Fecha limite: " + limite);
        int respuesta = leerEntero("Confirmar alquiler (1 = Si, otro = No): ");
        if (respuesta == 1) {
            juegoAlquiler[totalAlquileres] = i;
            clientes[totalAlquileres] = cliente;
            diasAlquiler[totalAlquileres] = dias;
            montoAlquiler[totalAlquileres] = total;
            fechaAlquiler[totalAlquileres] = hoy;
            fechaLimite[totalAlquileres] = limite;
            activo[totalAlquileres] = true;
            cantidades[i]--;
            totalAlquileres++;
            System.out.printf("Alquiler registrado. Codigo: %d%n", totalAlquileres);
        } else {
            System.out.println("Alquiler cancelado");
        }
    }

    static void mostrarDetalleAlquiler(int i) {
        int juego = juegoAlquiler[i];
        System.out.println("------------------------------");
        System.out.printf("Codigo de alquiler: %d%n", i + 1);
        System.out.println("Cliente: " + clientes[i]);
        System.out.println("Videojuego: " + nombres[juego]);
        System.out.println("Plataforma: " + plataformas[juego]);
        System.out.printf("Dias contratados: %d%n", diasAlquiler[i]);
        System.out.printf("Monto: L. %.2f%n", montoAlquiler[i]);
        System.out.println("Fecha de alquiler: " + fechaAlquiler[i]);
        System.out.println("Fecha limite: " + fechaLimite[i]);
        if (activo[i]) {
            if (LocalDate.now().isAfter(fechaLimite[i])) {
                System.out.println("Estado: Vencido");
            } else {
                System.out.println("Estado: Activo");
            }
        } else {
            System.out.println("Estado: Devuelto");
            System.out.println("Fecha de devolucion: " + fechaDevolucion[i]);
        }
    }

    static void mostrarAlquileres() {
        System.out.println("\n=== ALQUILERES ACTIVOS ===");
        int contador = 0;
        for (int i = 0; i < totalAlquileres; i++) {
            if (activo[i]) {
                mostrarDetalleAlquiler(i);
                contador++;
            }
        }
        if (contador == 0) {
            System.out.println("No hay alquileres activos");
        }
        System.out.printf("Total activos: %d%n", contador);
    }

    static void devolverVideojuego() {
        int pendientes = 0;
        for (int i = 0; i < totalAlquileres; i++) {
            if (activo[i]) {
                pendientes++;
            }
        }
        if (pendientes == 0) {
            System.out.println("No hay devoluciones pendientes");
            return;
        }
        mostrarAlquileres();
        int codigo = leerEntero("Codigo de alquiler (0 para cancelar): ");
        if (codigo == 0) {
            return;
        }
        if (codigo < 1 || codigo > totalAlquileres) {
            System.out.println("Codigo invalido");
            return;
        }
        int i = codigo - 1;
        if (!activo[i]) {
            System.out.println("Este alquiler ya fue devuelto");
            return;
        }
        int juego = juegoAlquiler[i];
        if (cantidades[juego] == Integer.MAX_VALUE) {
            System.out.println("No hay capacidad para registrar otra unidad");
            return;
        }
        int respuesta = leerEntero("Confirmar devolucion (1 = Si, otro = No): ");
        if (respuesta == 1) {
            fechaDevolucion[i] = LocalDate.now();
            activo[i] = false;
            cantidades[juego]++;
            if (fechaDevolucion[i].isAfter(fechaLimite[i])) {
                System.out.println("El videojuego fue devuelto fuera de plazo");
            }
            System.out.println("Devolucion registrada correctamente");
            System.out.printf("Unidades disponibles: %d%n", cantidades[juego]);
        } else {
            System.out.println("Devolucion cancelada");
        }
    }

    static void historialAlquileres() {
        System.out.println("\n=== HISTORIAL DE ALQUILERES ===");
        double ingresos = 0;
        if (totalAlquileres == 0) {
            System.out.println("No hay alquileres registrados");
        } else {
            for (int i = 0; i < totalAlquileres; i++) {
                mostrarDetalleAlquiler(i);
                ingresos += montoAlquiler[i];
            }
            System.out.printf("Total de alquileres: %d%n", totalAlquileres);
            System.out.printf("Ingresos por alquiler: L. %.2f%n", ingresos);
        }
    }
}//Fin Class