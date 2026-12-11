import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String opcion = "s"; // empieza en "s" para ejecutar el ciclo al menos una vez

        while (opcion.equalsIgnoreCase("s")) { 
            int totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contBajo = 0, contMedio = 0, contAlto = 0, contExcelente = 0;
            int mayorValor = -1;
            int menorValor = 501; // superior al límite máximo de 500

            System.out.println("SISTEMA DE DISTRIBUCIÓN LOGÍSTICA");
            System.out.println("Ingrese la cantidad de repartidores a procesar:");
            int cantRepartidores = sc.nextInt();

            while (cantRepartidores <= 0) { 
                System.out.println("Error: La cantidad de repartidores debe ser mayor a 0. Intente de nuevo:");
                cantRepartidores = sc.nextInt();
            }

            for (int i = 1; i <= cantRepartidores; i++) { 
                System.out.println("REPARTIDOR #" + i + " (Grupo de 12 registros)");

                int totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) { 
                    System.out.println("Ingrese paquetes entregados (Registro " + j + "/12) [0 - 500]:");
                    float entregas = sc.nextFloat();

                    while (entregas < 0 || entregas > 500) { 
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Registro inválido (fuera de rango 0-500). Ingrese nuevamente:");
                        entregas = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += entregas;
                    totalGeneral += entregas;

                    if (entregas > mayorValor) {
                        mayorValor = (int) entregas;
                    }

                    if (entregas < menorValor) {
                        menorValor = (int) entregas;
                    }

                    int nivel;
                    if (entregas < 250) {
                        if (entregas < 100) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (entregas <= 400) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { // clasifica según nivel
                        case 1:
                            clasificacionRegistro = "Bajo cumplimiento";
                            contBajo++;
                            break;
                        case 2:
                            clasificacionRegistro = "Cumplimiento regular";
                            contMedio++;
                            break;
                        case 3:
                            clasificacionRegistro = "Buen cumplimiento";
                            contAlto++;
                            break;
                        case 4:
                            clasificacionRegistro = "Cumplimiento sobresaliente";
                            contExcelente++;
                            break;
                    }

                    if (entregas == 500) { 
                        System.out.println("  = ¡Meta máxima alcanzada! Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("  = Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / 12f; 
                System.out.println(">> Resumen Repartidor #" + i + ": Total paquetes = " + totalParcial
                        + " | Promedio = " + promedioParcial
                        + " | Rechazos = " + rechazadosParcial);
            }

            float promedioGeneral = (float) totalGeneral / validosTotal; 
            String clasificacionFinal;

            if (promedioGeneral >= 350f) {
                clasificacionFinal = "OPERACIÓN ÓPTIMA";
            } else if (promedioGeneral >= 200f) {
                clasificacionFinal = "OPERACIÓN ACEPTABLE";
            } else {
                clasificacionFinal = "OPERACIÓN DEFICIENTE";
            }

            System.out.println("INFORME GENERAL DE ENTREGAS");
            System.out.println("Total de paquetes procesados: " + totalGeneral);
            System.out.println("Cantidad de registros válidos: " + validosTotal);
            System.out.println("Cantidad de registros rechazados: " + rechazadosTotal);
            System.out.println("Promedio general de entregas: " + promedioGeneral);
            System.out.println("Mayor valor registrado: " + mayorValor);
            System.out.println("Menor valor registrado: " + menorValor);
            System.out.println("Desglose -> Bajo: " + contBajo + " | Regular: " + contMedio
                    + " | Bueno: " + contAlto + " | Sobresaliente: " + contExcelente);
            System.out.println("Clasificación final del sistema: " + clasificacionFinal);

            System.out.println("¿Desea procesar otro lote de repartidores? (S/N):");
            opcion = sc.next(); 
        }

        System.out.println("Sistema finalizado.");
        sc.close(); 
    }
}