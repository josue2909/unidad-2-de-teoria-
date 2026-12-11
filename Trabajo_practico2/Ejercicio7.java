import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String opcion = "S"; 

        while (opcion.equalsIgnoreCase("S")) { // repite si elige "S"
            float totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contBajo = 0, contModerado = 0, contAlto = 0, contIntensivo = 0;
            float mayorValor = -1;
            float menorValor = 31; 

            System.out.println("Ingrese la cantidad de lectores a procesar:");
            int cantLectores = sc.nextInt();

            while (cantLectores <= 0) { 
                System.out.println("Error: la cantidad debe ser mayor a 0. Ingrese nuevamente:");
                cantLectores = sc.nextInt();
            }

            for (int i = 1; i <= cantLectores; i++) { 
                float totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) { 
                    System.out.println("Ingrese los libros prestados (0 a 30) - Registro " + j + "/12:");
                    float libros = sc.nextFloat();

                    while (libros < 0 || libros > 30) { 
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: cantidad fuera de rango (0 a 30). Ingrese nuevamente:");
                        libros = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += libros;
                    totalGeneral += libros;

                    if (libros > mayorValor) { 
                        mayorValor = libros;
                    }

                    if (libros < menorValor) { 
                        menorValor = libros;
                    }

                    int nivel;
                    if (libros < 15) {
                        if (libros < 5) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (libros <= 25) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { // clasifica según nivel
                        case 1:
                            clasificacionRegistro = "Préstamo bajo";
                            contBajo++;
                            break;
                        case 2:
                            clasificacionRegistro = "Préstamo moderado";
                            contModerado++;
                            break;
                        case 3:
                            clasificacionRegistro = "Préstamo alto";
                            contAlto++;
                            break;
                        case 4:
                            clasificacionRegistro = "Préstamo intensivo";
                            contIntensivo++;
                            break;
                    }

                    if (libros == 30) { 
                        System.out.println("Límite máximo de préstamo alcanzado - Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / validosParcial; // promedio del lector
                System.out.println("Lector " + i + " -> Total libros: " + totalParcial
                        + " | Promedio: " + promedioParcial
                        + " | Rechazados: " + rechazadosParcial);
            }

            float promedioGeneral = totalGeneral / validosTotal; // promedio general
            String clasificacionFinal;

            if (promedioGeneral >= 18) {
                clasificacionFinal = "Actividad Bibliotecaria Alta";
            } else if (promedioGeneral >= 8) {
                clasificacionFinal = "Actividad Bibliotecaria Moderada";
            } else {
                clasificacionFinal = "Actividad Bibliotecaria Baja";
            }

            System.out.println("=== INFORME FINAL ===");
            System.out.println("Total procesado (libros): " + totalGeneral);
            System.out.println("Registros válidos: " + validosTotal);
            System.out.println("Registros rechazados: " + rechazadosTotal);
            System.out.println("Promedio general (libros): " + promedioGeneral);
            System.out.println("Mayor valor (libros): " + mayorValor);
            System.out.println("Menor valor (libros): " + menorValor);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("¿Desea repetir la operación? (S/N):");
            opcion = sc.next(); 
        }

        sc.close(); 
    }
}