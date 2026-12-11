import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String respRepetir = "s"; // controla si se repite todo el sistema

        while (respRepetir.equalsIgnoreCase("s")) {
            float totalGeneral = 0f;
            int validosTotal = 0, rechazadosTotal = 0, especialesTotal = 0;
            int contBajo = 0, contModerado = 0, contAlto = 0, contIntensivo = 0;
            float mayorGeneral = -1f, menorGeneral = 31f;
            float mejorPromedio = -1f, peorPromedio = 31f;
            int idMejorGrupo = 0, idPeorGrupo = 0;

            System.out.println("Ingrese la cantidad de grupos de préstamos:");
            int cantGrupos = sc.nextInt();

            while (cantGrupos <= 0) {
                System.out.println("Error: debe ser mayor a 0. Ingrese nuevamente:");
                cantGrupos = sc.nextInt();
            }

            // recorre cada grupo
            for (int i = 1; i <= cantGrupos; i++) {
                float totalParcial = 0f;
                int validosParcial = 0, rechazadosParcial = 0, especialesParcial = 0;
                float mayorParcial = -1f, menorParcial = 31f;

                // recorre los 12 registros del grupo
                for (int j = 1; j <= 12; j++) {
                    System.out.println("Grupo " + i + " - Registro " + j + "/12 (libros 0 a 30):");
                    float libros = sc.nextFloat();

                    while (libros < 0f || libros > 30f) {
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: fuera de rango (0 a 30). Ingrese nuevamente:");
                        libros = sc.nextFloat();
                    }

                    // suma registros válidos y acumula libros
                    validosParcial++;
                    validosTotal++;
                    totalParcial += libros;
                    totalGeneral += libros;

                    // actualiza máximos y mínimos parciales y generales
                    if (libros > mayorParcial) mayorParcial = libros;
                    if (libros < menorParcial) menorParcial = libros;
                    if (libros > mayorGeneral) mayorGeneral = libros;
                    if (libros < menorGeneral) menorGeneral = libros;

                    // cuenta préstamos en los límites 0 o 30 libros
                    if (libros == 0f || libros == 30f) {
                        especialesParcial++;
                        especialesTotal++;
                    }

                    // determina el nivel según grupo y cantidad de libros
                    int nivel;
                    if (i <= 2) {
                        if (libros < 15f) {
                            nivel = (libros < 5f) ? 1 : 2;
                        } else {
                            nivel = (libros <= 25f) ? 3 : 4;
                        }
                    } else {
                        if (libros < 12f) {
                            nivel = (libros < 4f) ? 1 : 2;
                        } else {
                            nivel = (libros <= 22f) ? 3 : 4;
                        }
                    }

                    // clasifica el nivel y suma a su categoría
                    String clasificacion = "";
                    switch (nivel) {
                        case 1: clasificacion = "Préstamo bajo"; contBajo++; break;
                        case 2: clasificacion = "Préstamo moderado"; contModerado++; break;
                        case 3: clasificacion = "Préstamo alto"; contAlto++; break;
                        case 4: clasificacion = "Préstamo intensivo"; contIntensivo++; break;
                    }

                    // muestra aviso si alcanzó el tope de libros
                    if (libros == 30f) {
                        System.out.println("Tope máximo de préstamos (30 libros) -> " + clasificacion);
                    } else {
                        System.out.println("Clasificación: " + clasificacion);
                    }
                }
                // el promedio parcial se calcula dejando de lado la división por cero 
                float promedioParcial = (validosParcial > 0) ? (totalParcial / validosParcial) : 0f;

                // clasifica el promedio del grupo
                String estadoParcial;
                if (promedioParcial >= 18f) estadoParcial = "Actividad Alta";
                else if (promedioParcial >= 8f) estadoParcial = "Actividad Moderada";
                else estadoParcial = "Actividad Baja";

                // compara promedios entre grupos
                if (promedioParcial > mejorPromedio) { mejorPromedio = promedioParcial; idMejorGrupo = i; }
                if (promedioParcial < peorPromedio) { peorPromedio = promedioParcial; idPeorGrupo = i; }

                // muestra informe parcial del grupo
                System.out.println("\n--- INFORME PARCIAL - GRUPO #" + i + " ---");
                System.out.println("Total libros: " + totalParcial + " | Válidos: " + validosParcial + " | Rechazados: " + rechazadosParcial);
                System.out.printf("Promedio: %.2f | Máximo: %.2f | Mínimo: %.2f | Especiales: %d%n", promedioParcial, mayorParcial, menorParcial, especialesParcial);
                System.out.println("Estado: " + estadoParcial + "\n");
            }

            // calcula promedio general y porcentajes
            float promedioGeneral = (validosTotal > 0) ? (totalGeneral / validosTotal) : 0f;
            float pctBajo = (validosTotal > 0) ? (contBajo * 100f / validosTotal) : 0f;
            float pctMod = (validosTotal > 0) ? (contModerado * 100f / validosTotal) : 0f;
            float pctAlto = (validosTotal > 0) ? (contAlto * 100f / validosTotal) : 0f;
            float pctInt = (validosTotal > 0) ? (contIntensivo * 100f / validosTotal) : 0f;

            // clasifica la actividad bibliotecaria general
            String clasificacionGeneral;
            if (promedioGeneral >= 18f) clasificacionGeneral = "ACTIVIDAD BIBLIOTECARIA ALTA";
            else if (promedioGeneral >= 8f) clasificacionGeneral = "ACTIVIDAD BIBLIOTECARIA MODERADA";
            else clasificacionGeneral = "ACTIVIDAD BIBLIOTECARIA BAJA";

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
                        System.out.printf("Porcentajes -> Bajo: %.2f%% | Moderado: %.2f%% | Alto: %.2f%% | Intensivo: %.2f%%%n", pctBajo, pctMod, pctAlto, pctInt);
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