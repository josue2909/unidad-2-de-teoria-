import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String opcion = "S"; 

        while (opcion.equalsIgnoreCase("S")) { // repite si elige "S"
            float totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contCritico = 0, contBajo = 0, contNormal = 0, contAlto = 0;
            float mayorValor = -1;
            float menorValor = 1001;

            System.out.println("Ingrese la cantidad de productos a procesar:");
            int cantProductos = sc.nextInt();

            while (cantProductos <= 0) { 
                System.out.println("Error: la cantidad debe ser mayor a 0. Ingrese nuevamente:");
                cantProductos = sc.nextInt();
            }

            for (int i = 1; i <= cantProductos; i++) { 
                float totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) {
                    System.out.println("Ingrese el stock en unidades (0 a 1000) - Registro " + j + "/12:");
                    float stock = sc.nextFloat();

                    while (stock < 0 || stock > 1000) { // valida rango de 0 a 1000
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: stock fuera de rango (0 a 1000). Ingrese nuevamente:");
                        stock = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += stock;
                    totalGeneral += stock;

                    if (stock > mayorValor) { 
                        mayorValor = stock;
                    }

                    if (stock < menorValor) { 
                        menorValor = stock;
                    }

                    int nivel;
                    if (stock < 500) {
                        if (stock < 100) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (stock <= 800) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { 
                        case 1:
                            clasificacionRegistro = "Stock crítico";
                            contCritico++;
                            break;
                        case 2:
                            clasificacionRegistro = "Stock bajo";
                            contBajo++;
                            break;
                        case 3:
                            clasificacionRegistro = "Stock normal";
                            contNormal++;
                            break;
                        case 4:
                            clasificacionRegistro = "Stock alto";
                            contAlto++;
                            break;
                    }

                    if (stock == 0) { 
                        System.out.println("Alerta: producto sin existencias - Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / validosParcial; // promedio del producto
                System.out.println("Producto " + i + " -> Total unidades: " + totalParcial
                        + " | Promedio: " + promedioParcial
                        + " | Rechazados: " + rechazadosParcial);
            }

            float promedioGeneral = totalGeneral / validosTotal; // promedio general
            String clasificacionFinal;

            if (promedioGeneral >= 600) {
                clasificacionFinal = "Inventario Bien Abastecido";
            } else if (promedioGeneral >= 250) {
                clasificacionFinal = "Inventario Moderado";
            } else {
                clasificacionFinal = "Inventario en Riesgo de Agotamiento";
            }

            System.out.println("=== INFORME FINAL ===");
            System.out.println("Total procesado (unidades): " + totalGeneral);
            System.out.println("Registros válidos: " + validosTotal);
            System.out.println("Registros rechazados: " + rechazadosTotal);
            System.out.println("Promedio general (unidades): " + promedioGeneral);
            System.out.println("Mayor valor (unidades): " + mayorValor);
            System.out.println("Menor valor (unidades): " + menorValor);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("¿Desea repetir la operación? (S/N):");
            opcion = sc.next(); 
        }

        sc.close(); 
    }
}