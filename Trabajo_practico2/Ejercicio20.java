import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String respRepetir = "s"; // es el control cuando se repite el sistema 

        while (respRepetir.equalsIgnoreCase("s")) {
            float totalGeneral = 0f;
            int validosTotal = 0, rechazadosTotal = 0, especialesTotal = 0;
            int contBaja = 0, contModerada = 0, contAlta = 0, contCritica = 0;
            float mayorGeneral = -1f, menorGeneral = 101f;
            float mejorPromedio = -1f, peorPromedio = 101f;
            int idMejorGrupo = 0, idPeorGrupo = 0;

            System.out.println("Ingrese la cantidad de grupos de pacientes:");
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
                    System.out.println("Grupo " + i + " - Registro " + j + "/12 (prioridad 1 a 100):");
                    float prioridad = sc.nextFloat();

                    // rechaza prioridades fuera del rango 1 a 100
                    while (prioridad < 1f || prioridad > 100f) {
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: fuera de rango (1 a 100). Ingrese nuevamente:");
                        prioridad = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += prioridad;
                    totalGeneral += prioridad;

                    // actualiza máximos y mínimos parciales y generales
                    if (prioridad > mayorParcial) mayorParcial = prioridad;
                    if (prioridad < menorParcial) menorParcial = prioridad;
                    if (prioridad > mayorGeneral) mayorGeneral = prioridad;
                    if (prioridad < menorGeneral) menorGeneral = prioridad;

                    // cuenta prioridades en los extremos 1 o 100
                    if (prioridad == 1f || prioridad == 100f) {
                        especialesParcial++;
                        especialesTotal++;
                    }

                    // determina el nivel según grupo y prioridad
                    int nivel;
                    if (i <= 2) {
                        if (prioridad < 50f) {
                            nivel = (prioridad < 25f) ? 1 : 2;
                        } else {
                            nivel = (prioridad <= 80f) ? 3 : 4;
                        }
                    } else {
                        if (prioridad < 55f) {
                            nivel = (prioridad < 30f) ? 1 : 2;
                        } else {
                            nivel = (prioridad <= 85f) ? 3 : 4;
                        }
                    }

                    // clasifica el nivel y suma a su categoría
                    String clasificacion = "";
                    switch (nivel) {
                        case 1: clasificacion = "Prioridad baja"; contBaja++; break;
                        case 2: clasificacion = "Prioridad moderada"; contModerada++; break;
                        case 3: clasificacion = "Prioridad alta"; contAlta++; break;
                        case 4: clasificacion = "Prioridad crítica"; contCritica++; break;
                    }

                    if (prioridad == 100f) {
                        System.out.println("Emergencia máxima (100 puntos) -> " + clasificacion);
                    } else {
                        System.out.println("Clasificación: " + clasificacion);
                    }
                }

                // calcula promedio parcial evitando división por cero
                float promedioParcial = (validosParcial > 0) ? (totalParcial / validosParcial) : 0f;

                // clasifica el promedio del grupo
                String estadoParcial;
                if (promedioParcial >= 70f) estadoParcial = "Alta Urgencia";
                else if (promedioParcial >= 35f) estadoParcial = "Urgencia Moderada";
                else estadoParcial = "Urgencia Baja";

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
            float pctBaja = (validosTotal > 0) ? (contBaja * 100f / validosTotal) : 0f;
            float pctMod = (validosTotal > 0) ? (contModerada * 100f / validosTotal) : 0f;
            float pctAlta = (validosTotal > 0) ? (contAlta * 100f / validosTotal) : 0f;
            float pctCrit = (validosTotal > 0) ? (contCritica * 100f / validosTotal) : 0f;

            // clasifica la atención hospitalaria general
            String clasificacionGeneral;
            if (promedioGeneral >= 70f) clasificacionGeneral = "ATENCION HOSPITALARIA DE ALTA URGENCIA";
            else if (promedioGeneral >= 35f) clasificacionGeneral = "ATENCION HOSPITALARIA MODERADA";
            else clasificacionGeneral = "ATENCION HOSPITALARIA BAJA";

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
                        System.out.println("Total: " + totalGeneral + " pts | Válidos: " + validosTotal + " | Rechazados: " + rechazadosTotal);
                        System.out.printf("Promedio: %.2f | Máx: %.2f | Mín: %.2f | Especiales: %d%n", promedioGeneral, mayorGeneral, menorGeneral, especialesTotal);
                        System.out.printf("Porcentajes -> Baja: %.2f%% | Moderada: %.2f%% | Alta: %.2f%% | Crítica: %.2f%%%n", pctBaja, pctMod, pctAlta, pctCrit);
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