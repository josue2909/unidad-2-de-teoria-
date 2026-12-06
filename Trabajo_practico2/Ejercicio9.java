import java.util.Scanner;

public class Ejercicio9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String opcion = "S";

        while (opcion.equalsIgnoreCase("S")) { // repite si elige "S"
            float totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contBaja = 0, contModerada = 0, contAlta = 0, contCritica = 0;
            float mayorValor = -1;
            float menorValor = 101; 

            System.out.println("Ingrese la cantidad de pacientes a procesar:");
            int cantPacientes = sc.nextInt();

            while (cantPacientes <= 0) { 
                System.out.println("Error: la cantidad debe ser mayor a 0. Ingrese nuevamente:");
                cantPacientes = sc.nextInt();
            }

            for (int i = 1; i <= cantPacientes; i++) { 
                // acumuladores y contadores parciales del paciente
                float totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) { 
                    System.out.println("Ingrese el nivel de prioridad en puntos (1 a 100) - Registro " + j + "/12:");
                    float prioridad = sc.nextFloat();

                    while (prioridad < 1 || prioridad > 100) { 
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: prioridad fuera de rango (1 a 100). Ingrese nuevamente:");
                        prioridad = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += prioridad;
                    totalGeneral += prioridad;

                    if (prioridad > mayorValor) { 
                        mayorValor = prioridad;
                    }

                    if (prioridad < menorValor) { 
                        menorValor = prioridad;
                    }

                    int nivel;
                    if (prioridad < 50) {
                        if (prioridad < 25) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (prioridad <= 80) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { // clasifica según nivel
                        case 1:
                            clasificacionRegistro = "Prioridad baja";
                            contBaja++;
                            break;
                        case 2:
                            clasificacionRegistro = "Prioridad moderada";
                            contModerada++;
                            break;
                        case 3:
                            clasificacionRegistro = "Prioridad alta";
                            contAlta++;
                            break;
                        case 4:
                            clasificacionRegistro = "Prioridad crítica";
                            contCritica++;
                            break;
                    }

                    if (prioridad == 100) { 
                        System.out.println("Emergencia máxima registrada - Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / validosParcial; // promedio del paciente
                System.out.println("Paciente " + i + " -> Total puntos: " + totalParcial
                        + " | Promedio: " + promedioParcial
                        + " | Rechazados: " + rechazadosParcial);
            }

            float promedioGeneral = totalGeneral / validosTotal; // promedio general
            String clasificacionFinal;

            if (promedioGeneral >= 70) {
                clasificacionFinal = "Atención Hospitalaria de Alta Urgencia";
            } else if (promedioGeneral >= 35) {
                clasificacionFinal = "Atención Hospitalaria Moderada";
            } else {
                clasificacionFinal = "Atención Hospitalaria Baja";
            }

            System.out.println("=== INFORME FINAL ===");
            System.out.println("Total procesado (puntos): " + totalGeneral);
            System.out.println("Registros válidos: " + validosTotal);
            System.out.println("Registros rechazados: " + rechazadosTotal);
            System.out.println("Promedio general (puntos): " + promedioGeneral);
            System.out.println("Mayor valor (puntos): " + mayorValor);
            System.out.println("Menor valor (puntos): " + menorValor);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("¿Desea repetir la operación? (S/N):");
            opcion = sc.next(); 
        }

        sc.close(); 
    }
}