import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String opcion = "S"; 

        while (opcion.equalsIgnoreCase("S")) { // repite si elige "S"
            float totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contInicial = 0, contIntermedio = 0, contAvanzado = 0, contElite = 0;
            float mayorValor = -1;
            float menorValor = 501; 

            System.out.println("Ingrese la cantidad de participantes a procesar:");
            int cantParticipantes = sc.nextInt();

            while (cantParticipantes <= 0) { 
                System.out.println("Error: la cantidad debe ser mayor a 0. Ingrese nuevamente:");
                cantParticipantes = sc.nextInt();
            }

            for (int i = 1; i <= cantParticipantes; i++) { 
                float totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) { 
                    System.out.println("Ingrese la puntuación en puntos (0 a 500) - Registro " + j + "/12:");
                    float puntuacion = sc.nextFloat();

                    while (puntuacion < 0 || puntuacion > 500) { 
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: puntuación fuera de rango (0 a 500). Ingrese nuevamente:");
                        puntuacion = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += puntuacion;
                    totalGeneral += puntuacion;

                    if (puntuacion > mayorValor) { 
                        mayorValor = puntuacion;
                    }

                    if (puntuacion < menorValor) { 
                        menorValor = puntuacion;
                    }

                    int nivel;
                    if (puntuacion < 250) {
                        if (puntuacion < 100) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (puntuacion <= 400) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { // clasifica según nivel
                        case 1:
                            clasificacionRegistro = "Desempeño inicial";
                            contInicial++;
                            break;
                        case 2:
                            clasificacionRegistro = "Desempeño intermedio";
                            contIntermedio++;
                            break;
                        case 3:
                            clasificacionRegistro = "Desempeño avanzado";
                            contAvanzado++;
                            break;
                        case 4:
                            clasificacionRegistro = "Desempeño élite";
                            contElite++;
                            break;
                    }

                    if (puntuacion == 500) { 
                        System.out.println("Puntaje perfecto alcanzado - Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / validosParcial; // promedio del participante
                System.out.println("Participante " + i + " -> Total puntos: " + totalParcial
                        + " | Promedio: " + promedioParcial
                        + " | Rechazados: " + rechazadosParcial);
            }

            float promedioGeneral = totalGeneral / validosTotal; // promedio general
            String clasificacionFinal;

            if (promedioGeneral >= 350) {
                clasificacionFinal = "Nivel de Torneo Alto";
            } else if (promedioGeneral >= 180) {
                clasificacionFinal = "Nivel de Torneo Intermedio";
            } else {
                clasificacionFinal = "Nivel de Torneo Bajo";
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