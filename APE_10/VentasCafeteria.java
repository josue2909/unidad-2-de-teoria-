<<<<<<< HEAD
import java.util.Scanner;

public class VentasCafeteria {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numClientes, opcion, cantidad;
        String nombre;
        float precio = 0, subtotal, totalVentas = 0;

        System.out.print("Cantidad de clientes: ");
        numClientes = sc.nextInt();

        for (int i = 1; i <= numClientes; i++) {
            sc.nextLine();
            System.out.print("Nombre del cliente: ");
            nombre = sc.nextLine();

            do {
                System.out.print("Producto (1=Cafe, 2=Sandwich, 3=Jugo): ");
                opcion = sc.nextInt();
                if (opcion < 1 || opcion > 3) {
                    System.out.println("Opcion invalida.");
                }
            } while (opcion < 1 || opcion > 3);

            System.out.print("Cantidad: ");
            cantidad = sc.nextInt();

            switch (opcion) {
                case 1 -> precio = 1.50f;
                case 2 -> precio = 2.50f;
                case 3 -> precio = 2.00f;
            }

            subtotal = precio * cantidad;
            totalVentas += subtotal;

            System.out.println(nombre + " debe pagar: $" + subtotal);
        }

        System.out.println("Total recaudado: $" + totalVentas);
        sc.close();
    }
=======
import java.util.Scanner;

public class VentasCafeteria {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numClientes, opcion, cantidad;
        String nombre;
        float precio = 0, subtotal, totalVentas = 0;

        System.out.print("Cantidad de clientes: ");
        numClientes = sc.nextInt();

        for (int i = 1; i <= numClientes; i++) {
            sc.nextLine();
            System.out.print("Nombre del cliente: ");
            nombre = sc.nextLine();

            do {
                System.out.print("Producto (1=Cafe, 2=Sandwich, 3=Jugo): ");
                opcion = sc.nextInt();
                if (opcion < 1 || opcion > 3) {
                    System.out.println("Opcion invalida.");
                }
            } while (opcion < 1 || opcion > 3);

            System.out.print("Cantidad: ");
            cantidad = sc.nextInt();

            switch (opcion) {
                case 1 -> precio = 1.50f;
                case 2 -> precio = 2.50f;
                case 3 -> precio = 2.00f;
            }

            subtotal = precio * cantidad;
            totalVentas += subtotal;

            System.out.println(nombre + " debe pagar: $" + subtotal);
        }

        System.out.println("Total recaudado: $" + totalVentas);
        sc.close();
    }
>>>>>>> master
}