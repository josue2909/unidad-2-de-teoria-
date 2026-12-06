import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String opcion = "S"; 

        while (opcion.equalsIgnoreCase("S")) { // repite si elige "S"
            float totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contBajo = 0, contModerado = 0, contAlto = 0, contCritico = 0;
            float mayorValor = -1;
            float menorValor = 1001; 

            System.out.println("Ingrese la cantidad de medidores a procesar:");
            int cantMedidores = sc.nextInt();

            while (cantMedidores <= 0) { // por lo menos un medidor 
                System.out.println("Error: la cantidad debe ser mayor a 0. Ingrese nuevamente:");
                cantMedidores = sc.nextInt();
            }

            for (int i = 1; i <= cantMedidores; i++) { 
                float totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) { 
                    System.out.println("Ingrese el consumo en kWh (1 a 1000) - Registro " + j + "/12:");
                    float consumo = sc.nextFloat();

                    while (consumo < 1 || consumo > 1000) { 
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: consumo fuera de rango (1 a 1000). Ingrese nuevamente:");
                        consumo = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += consumo;
                    totalGeneral += consumo;

                    if (consumo > mayorValor) { 
                        mayorValor = consumo;
                    }

                    if (consumo < menorValor) { 
                        menorValor = consumo;
                    }

                    int nivel;
                    if (consumo < 500) {
                        if (consumo < 150) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (consumo <= 800) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { // clasifica según nivel
                        case 1:
                            clasificacionRegistro = "Consumo bajo";
                            contBajo++;
                            break;
                        case 2:
                            clasificacionRegistro = "Consumo moderado";
                            contModerado++;
                            break;
                        case 3:
                            clasificacionRegistro = "Consumo alto";
                            contAlto++;
                            break;
                        case 4:
                            clasificacionRegistro = "Consumo crítico";
                            contCritico++;
                            break;
                    }

                    if (consumo == 1000) { 
                        System.out.println("Límite máximo de consumo alcanzado - Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / validosParcial; // promedio del medidor
                System.out.println("Medidor " + i + " -> Total kWh: " + totalParcial
                        + " | Promedio: " + promedioParcial
                        + " | Rechazados: " + rechazadosParcial);
            }

            float promedioGeneral = totalGeneral / validosTotal; // promedio general
            String clasificacionFinal;

            if (promedioGeneral >= 600) {
                clasificacionFinal = "Demanda Eléctrica Alta";
            } else if (promedioGeneral >= 250) {
                clasificacionFinal = "Demanda Eléctrica Moderada";
            } else {
                clasificacionFinal = "Demanda Eléctrica Baja";
            }

            System.out.println("=== INFORME FINAL ===");
            System.out.println("Total procesado (kWh): " + totalGeneral);
            System.out.println("Registros válidos: " + validosTotal);
            System.out.println("Registros rechazados: " + rechazadosTotal);
            System.out.println("Promedio general (kWh): " + promedioGeneral);
            System.out.println("Mayor valor (kWh): " + mayorValor);
            System.out.println("Menor valor (kWh): " + menorValor);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("¿Desea repetir la operación? (S/N):");
            opcion = sc.next(); 
        }

        sc.close(); 
    }
}