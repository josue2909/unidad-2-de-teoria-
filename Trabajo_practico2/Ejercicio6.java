import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String opcion = "S"; 

        while (opcion.equalsIgnoreCase("S")) { // repite si elige "S"
            float totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contCorta = 0, contMedia = 0, contLarga = 0, contExtensa = 0;
            float mayorValor = -1;
            float menorValor = 501; 

            System.out.println("Ingrese la cantidad de conductores a procesar:");
            int cantConductores = sc.nextInt();

            while (cantConductores <= 0) { // al menos un conductor
                System.out.println("Error: la cantidad debe ser mayor a 0. Ingrese nuevamente:");
                cantConductores = sc.nextInt();
            }

            for (int i = 1; i <= cantConductores; i++) { 
                float totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) { 
                    System.out.println("Ingrese la distancia recorrida en km (1 a 500) - Registro " + j + "/12:");
                    float distancia = sc.nextFloat();

                    while (distancia < 1 || distancia > 500) { 
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: distancia fuera de rango (1 a 500). Ingrese nuevamente:");
                        distancia = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += distancia;
                    totalGeneral += distancia;

                    if (distancia > mayorValor) { 
                        mayorValor = distancia;
                    }

                    if (distancia < menorValor) { 
                        menorValor = distancia;
                    }

                    int nivel;
                    if (distancia < 200) {
                        if (distancia < 50) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (distancia <= 350) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { // clasifica según nivel
                        case 1:
                            clasificacionRegistro = "Ruta corta";
                            contCorta++;
                            break;
                        case 2:
                            clasificacionRegistro = "Ruta media";
                            contMedia++;
                            break;
                        case 3:
                            clasificacionRegistro = "Ruta larga";
                            contLarga++;
                            break;
                        case 4:
                            clasificacionRegistro = "Ruta extensa";
                            contExtensa++;
                            break;
                    }

                    if (distancia == 500) { 
                        System.out.println("Distancia máxima de ruta alcanzada - Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / validosParcial; // promedio del conductor
                System.out.println("Conductor " + i + " -> Total km: " + totalParcial
                        + " | Promedio: " + promedioParcial
                        + " | Rechazados: " + rechazadosParcial);
            }

            float promedioGeneral = totalGeneral / validosTotal; // promedio general
            String clasificacionFinal;

            if (promedioGeneral >= 250) {
                clasificacionFinal = "Operación de Transporte Alta";
            } else if (promedioGeneral >= 100) {
                clasificacionFinal = "Operación de Transporte Moderada";
            } else {
                clasificacionFinal = "Operación de Transporte Baja";
            }

            System.out.println("=== INFORME FINAL ===");
            System.out.println("Total procesado (km): " + totalGeneral);
            System.out.println("Registros válidos: " + validosTotal);
            System.out.println("Registros rechazados: " + rechazadosTotal);
            System.out.println("Promedio general (km): " + promedioGeneral);
            System.out.println("Mayor valor (km): " + mayorValor);
            System.out.println("Menor valor (km): " + menorValor);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("¿Desea repetir la operación? (S/N):");
            opcion = sc.next(); 
        }

        sc.close(); 
    }
}