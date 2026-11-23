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

public class PixelPointProject {
    static Scanner sc = new Scanner(System.in);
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
                    System.out.println("Opcion pendiente de desarrollo");
                    break;
                case 2:
                    System.out.println("Opcion pendiente de desarrollo");
                    break;
                case 3:
                    System.out.println("Opcion pendiente de desarrollo");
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

}//Fin Class