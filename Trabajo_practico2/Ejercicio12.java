import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String respRepetir = "s"; // controla si se repite todo el sistema

        while (respRepetir.equalsIgnoreCase("s")) {
            float totalGeneral = 0f;
            int validosTotal = 0, rechazadosTotal = 0, especialesTotal = 0;
            int contBajo = 0, contMedio = 0, contAlto = 0, contSobresaliente = 0;
            float mayorGeneral = -1f, menorGeneral = 101f;
            float mejorPromedio = -1f, peorPromedio = 101f;
            int idMejorGrupo = 0, idPeorGrupo = 0;

            System.out.println("Ingrese la cantidad de grupos académicos:");
            int cantGrupos = sc.nextInt();

            while (cantGrupos <= 0) {
                System.out.println("Error: debe ser mayor a 0. Ingrese nuevamente:");
                cantGrupos = sc.nextInt();
            }

            // recorre cada grupo
            for (int i = 1; i <= cantGrupos; i++) {
                float totalParcial = 0f;
                int validosParcial = 0, rechazadosParcial = 0, especialesParcial = 0;
                float mayorParcial = -1f, menorParcial = 101f;

                // recorre los 12 registros del grupo
                for (int j = 1; j <= 12; j++) {
                    System.out.println("Grupo " + i + " - Registro " + j + "/12 (promedio 0 a 100):");
                    float nota = sc.nextFloat();

                    while (nota < 0f || nota > 100f) {
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: fuera de rango (0 a 100). Ingrese nuevamente:");
                        nota = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += nota;
                    totalGeneral += nota;

                    // actualiza máximos y mínimos parciales y generales
                    if (nota > mayorParcial) mayorParcial = nota;
                    if (nota < menorParcial) menorParcial = nota;
                    if (nota > mayorGeneral) mayorGeneral = nota;
                    if (nota < menorGeneral) menorGeneral = nota;

                    if (nota == 0f || nota == 100f) {
                        especialesParcial++;
                        especialesTotal++;
                    }

                    int nivel;
                    if (i <= 2) {
                        if (nota < 70f) {
                            nivel = (nota < 50f) ? 1 : 2;
                        } else {
                            nivel = (nota < 90f) ? 3 : 4;
                        }
                    } else {
                        if (nota < 75f) {
                            nivel = (nota < 55f) ? 1 : 2;
                        } else {
                            nivel = (nota < 92f) ? 3 : 4;
                        }
                    }

                    // clasifica el nivel y suma a su categoría
                    String clasificacion = "";
                    switch (nivel) {
                        case 1: clasificacion = "Rendimiento bajo"; contBajo++; break;
                        case 2: clasificacion = "Rendimiento medio"; contMedio++; break;
                        case 3: clasificacion = "Rendimiento alto"; contAlto++; break;
                        case 4: clasificacion = "Rendimiento sobresaliente"; contSobresaliente++; break;
                    }

                    // muestra aviso si alcanzó 100 puntos
                    if (nota == 100f) {
                        System.out.println("Calificación perfecta (100) -> " + clasificacion);
                    } else {
                        System.out.println("Clasificación: " + clasificacion);
                    }
                }

                float promedioParcial = (validosParcial > 0) ? (totalParcial / validosParcial) : 0f;

                // clasifica el promedio del grupo
                String estadoParcial;
                if (promedioParcial >= 85f) estadoParcial = "Grupo Excelente";
                else if (promedioParcial >= 70f) estadoParcial = "Grupo Aprobado";
                else estadoParcial = "Grupo Reprobado";

                // compara promedios entre grupos
                if (promedioParcial > mejorPromedio) { mejorPromedio = promedioParcial; idMejorGrupo = i; }
                if (promedioParcial < peorPromedio) { peorPromedio = promedioParcial; idPeorGrupo = i; }

                // muestra informe parcial del grupo
                System.out.println("\n--- INFORME PARCIAL - GRUPO #" + i + " ---");
                System.out.println("Total puntos: " + totalParcial + " | Válidos: " + validosParcial + " | Rechazados: " + rechazadosParcial);
                System.out.printf("Promedio: %.2f | Máximo: %.2f | Mínimo: %.2f | Especiales: %d%n", promedioParcial, mayorParcial, menorParcial, especialesParcial);
                System.out.println("Estado: " + estadoParcial + "\n");
            }

            // calcula promedio general y porcentajes
            float promedioGeneral = (validosTotal > 0) ? (totalGeneral / validosTotal) : 0f;
            float pctBajo = (validosTotal > 0) ? (contBajo * 100f / validosTotal) : 0f;
            float pctMedio = (validosTotal > 0) ? (contMedio * 100f / validosTotal) : 0f;
            float pctAlto = (validosTotal > 0) ? (contAlto * 100f / validosTotal) : 0f;
            float pctSob = (validosTotal > 0) ? (contSobresaliente * 100f / validosTotal) : 0f;

            // clasifica el rendimiento académico general
            String clasificacionGeneral;
            if (promedioGeneral >= 85f) clasificacionGeneral = "RENDIMIENTO ACADEMICO SOBRESALIENTE";
            else if (promedioGeneral >= 70f) clasificacionGeneral = "RENDIMIENTO ACADEMICO APROBADO";
            else clasificacionGeneral = "RENDIMIENTO ACADEMICO DEFICIENTE";

            // menú interactivo para consultar resultados o repetir
            int opcionMenu = 0;
            respRepetir = "n";
            while (opcionMenu != 3 && opcionMenu != 4) {
                System.out.println("=== MENÚ ===\n1. Informe general\n2. Comparación entre grupos\n3. Otra ejecución\n4. Salir");
                opcionMenu = sc.nextInt();

                // valida opción entre 1 y 4
                while (opcionMenu < 1 || opcionMenu > 4) {
                    System.out.println("Opción inválida (1 a 4):");
                    opcionMenu = sc.nextInt();
                }

                switch (opcionMenu) {
                    case 1:
                        System.out.println("Total: " + totalGeneral + " | Válidos: " + validosTotal + " | Rechazados: " + rechazadosTotal);
                        System.out.printf("Promedio: %.2f | Máx: %.2f | Mín: %.2f | Especiales: %d%n", promedioGeneral, mayorGeneral, menorGeneral, especialesTotal);
                        System.out.printf("Porcentajes -> Bajo: %.2f%% | Medio: %.2f%% | Alto: %.2f%% | Sobresaliente: %.2f%%%n", pctBajo, pctMedio, pctAlto, pctSob);
                        System.out.println("Clasificación final: " + clasificacionGeneral);
                        break;
                    case 2:
                        System.out.printf("Mejor grupo: #%d (%.2f) | Peor grupo: #%d (%.2f)%n", idMejorGrupo, mejorPromedio, idPeorGrupo, peorPromedio);
                        break;
                    case 3: respRepetir = "s"; break;
                    case 4: respRepetir = "n"; break;
                }
            }
        }
        sc.close();
    }
}