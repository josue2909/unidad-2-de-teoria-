import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String opcion = "S"; 

        while (opcion.equalsIgnoreCase("S")) { 
            float totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contBajo = 0, contModerado = 0, contAlto = 0, contSobresaliente = 0;
            float mayorValor = -1;
            float menorValor = 5001; 

            System.out.println("Ingrese la cantidad de vendedores a procesar:");
            int cantVendedores = sc.nextInt();

            while (cantVendedores <= 0) { 
                System.out.println("Error: la cantidad debe ser mayor a 0. Ingrese nuevamente:");
                cantVendedores = sc.nextInt();
            }

            for (int i = 1; i <= cantVendedores; i++) { 
                float totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) { // recorre los 12 registros del vendedor
                    System.out.println("Ingrese el total vendido en dólares (100 a 5000) - Registro " + j + "/12:");
                    float venta = sc.nextFloat();

                    while (venta < 100 || venta > 5000) {
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: venta fuera de rango (100 a 5000). Ingrese nuevamente:");
                        venta = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += venta;
                    totalGeneral += venta;

                    if (venta > mayorValor) { 
                        mayorValor = venta;
                    }

                    if (venta < menorValor) { 
                        menorValor = venta;
                    }

                    int nivel;
                    if (venta < 2500) {
                        if (venta < 1000) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (venta < 4500) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { // clasifica según nivel
                        case 1:
                            clasificacionRegistro = "Venta baja";
                            contBajo++;
                            break;
                        case 2:
                            clasificacionRegistro = "Venta moderada";
                            contModerado++;
                            break;
                        case 3:
                            clasificacionRegistro = "Venta alta";
                            contAlto++;
                            break;
                        case 4:
                            clasificacionRegistro = "Venta sobresaliente";
                            contSobresaliente++;
                            break;
                    }

                    if (venta == 5000) { 
                        System.out.println("Tope máximo de venta alcanzado - Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / validosParcial; // promedio del vendedor
                System.out.println("Vendedor " + i + " -> Total vendido: $" + totalParcial
                        + " | Promedio: $" + promedioParcial
                        + " | Rechazados: " + rechazadosParcial);
            }

            float promedioGeneral = totalGeneral / validosTotal; // promedio general
            String clasificacionFinal;

            if (promedioGeneral >= 3500) {
                clasificacionFinal = "Rendimiento Comercial Óptimo";
            } else if (promedioGeneral >= 2000) {
                clasificacionFinal = "Rendimiento Comercial Aceptable";
            } else {
                clasificacionFinal = "Rendimiento Comercial Bajo";
            }

            System.out.println("=== INFORME FINAL ===");
            System.out.println("Total procesado ($): " + totalGeneral);
            System.out.println("Registros válidos: " + validosTotal);
            System.out.println("Registros rechazados: " + rechazadosTotal);
            System.out.println("Promedio general ($): " + promedioGeneral);
            System.out.println("Mayor valor ($): " + mayorValor);
            System.out.println("Menor valor ($): " + menorValor);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("¿Desea repetir la operación? (S/N):");
            opcion = sc.next(); 
        }

        sc.close(); 
    }
}