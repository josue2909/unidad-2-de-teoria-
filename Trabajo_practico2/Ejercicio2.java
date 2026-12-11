import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String opcion = "S"; 

        while (opcion.equalsIgnoreCase("S")) { // repite toda la operación si el usuario elige "S"
            float totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contReprobado = 0, contRegular = 0, contBueno = 0, contExcelente = 0;
            float mayorValor = -1;
            float menorValor = 101; 

            System.out.println("Ingrese la cantidad de estudiantes a procesar:");
            int cantEstudiantes = sc.nextInt();

            while (cantEstudiantes <= 0) { 
                System.out.println("Error: la cantidad debe ser mayor a 0. Ingrese nuevamente:");
                cantEstudiantes = sc.nextInt();
            }

            for (int i = 1; i <= cantEstudiantes; i++) { 
                float totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) { 
                    System.out.println("Ingrese la calificación en puntos (0 a 100) - Registro " + j + "/12:");
                    float calificacion = sc.nextFloat();

                    while (calificacion < 0 || calificacion > 100) { 
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: calificación fuera de rango (0 a 100). Ingrese nuevamente:");
                        calificacion = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += calificacion;
                    totalGeneral += calificacion;

                    if (calificacion > mayorValor) {
                        mayorValor = calificacion;
                    }

                    if (calificacion < menorValor) { 
                        menorValor = calificacion;
                    }

                    int nivel;
                    if (calificacion < 70) {
                        if (calificacion < 50) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (calificacion < 90) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { // clasifica según el nivel
                        case 1:
                            clasificacionRegistro = "Reprobado";
                            contReprobado++;
                            break;
                        case 2:
                            clasificacionRegistro = "Regular (Supletorio)";
                            contRegular++;
                            break;
                        case 3:
                            clasificacionRegistro = "Bueno (Aprobado)";
                            contBueno++;
                            break;
                        case 4:
                            clasificacionRegistro = "Excelente";
                            contExcelente++;
                            break;
                    }

                    if (calificacion == 100) { 
                        System.out.println("Calificación perfecta alcanzada - Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / validosParcial; // promedio del estudiante
                System.out.println("Estudiante " + i + " -> Total puntos: " + totalParcial
                        + " | Promedio: " + promedioParcial
                        + " | Rechazados: " + rechazadosParcial);
            }

            float promedioGeneral = totalGeneral / validosTotal; // promedio general
            String clasificacionFinal;

            if (promedioGeneral >= 85) {
                clasificacionFinal = "Rendimiento Académico Sobresaliente";
            } else if (promedioGeneral >= 70) {
                clasificacionFinal = "Rendimiento Académico Aprobado";
            } else {
                clasificacionFinal = "Rendimiento Académico Deficiente";
            }

            System.out.println("=== INFORME FINAL ===");
            System.out.println("Total procesado (puntos): " + totalGeneral);
            System.out.println("Registros válidos: " + validosTotal);
            System.out.println("Registros rechazados: " + rechazadosTotal);
            System.out.println("Promedio general: " + promedioGeneral);
            System.out.println("Mayor valor: " + mayorValor);
            System.out.println("Menor valor: " + menorValor);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("¿Desea repetir la operación? (S/N):");
            opcion = sc.next(); 
        }

        sc.close(); 
    }
}