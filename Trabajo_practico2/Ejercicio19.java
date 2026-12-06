import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String respRepetir = "s"; // controla si se repite todo el sistema

        while (respRepetir.equalsIgnoreCase("s")) {

            float totalGeneral = 0f;
            int validosTotal = 0, rechazadosTotal = 0, especialesTotal = 0;
            int contBajo = 0, contModerado = 0, contAlto = 0, contCritico = 0;
            float mayorGeneral = -1f, menorGeneral = 1001f;
            float mejorPromedio = -1f, peorPromedio = 1001f;
            int idMejorGrupo = 0, idPeorGrupo = 0;

            System.out.println("Ingrese la cantidad de grupos de medidores:");
            int cantGrupos = sc.nextInt();

            while (cantGrupos <= 0) {
                System.out.println("Error: debe ser mayor a 0. Ingrese nuevamente:");
                cantGrupos = sc.nextInt();
            }

            // recorre cada grupo
            for (int i = 1; i <= cantGrupos; i++) {
                float totalParcial = 0f;
                int validosParcial = 0, rechazadosParcial = 0, especialesParcial = 0;
                float mayorParcial = -1f, menorParcial = 1001f;

                // recorre los 12 registros del grupo
                for (int j = 1; j <= 12; j++) {
                    System.out.println("Grupo " + i + " - Registro " + j + "/12 (consumo kWh 1 a 1000):");
                    float consumo = sc.nextFloat();

                    while (consumo < 1f || consumo > 1000f) {
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: fuera de rango (1 a 1000). Ingrese nuevamente:");
                        consumo = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += consumo;
                    totalGeneral += consumo;

                    // actualiza máximos y mínimos parciales y generales
                    if (consumo > mayorParcial) mayorParcial = consumo;
                    if (consumo < menorParcial) menorParcial = consumo;
                    if (consumo > mayorGeneral) mayorGeneral = consumo;
                    if (consumo < menorGeneral) menorGeneral = consumo;

                    // cuenta registros en los límites 1 o 1000 kWh
                    if (consumo == 1f || consumo == 1000f) {
                        especialesParcial++;
                        especialesTotal++;
                    }

                    // determina el nivel según grupo y consumo
                    int nivel;
                    if (i <= 2) {
                        if (consumo < 500f) {
                            nivel = (consumo < 150f) ? 1 : 2;
                        } else {
                            nivel = (consumo <= 800f) ? 3 : 4;
                        }
                    } else {
                        if (consumo < 450f) {
                            nivel = (consumo < 120f) ? 1 : 2;
                        } else {
                            nivel = (consumo <= 750f) ? 3 : 4;
                        }
                    }

                    // clasifica el nivel y suma a su categoría
                    String clasificacion = "";
                    switch (nivel) {
                        case 1: clasificacion = "Consumo bajo"; contBajo++; break;
                        case 2: clasificacion = "Consumo moderado"; contModerado++; break;
                        case 3: clasificacion = "Consumo alto"; contAlto++; break;
                        case 4: clasificacion = "Consumo crítico"; contCritico++; break;
                    }

                    // muestra aviso si alcanzó el límite máximo de consumo
                    if (consumo == 1000f) {
                        System.out.println("Límite máximo de consumo (1000 kWh) -> " + clasificacion);
                    } else {
                        System.out.println("Clasificación: " + clasificacion);
                    }
                }

                // se calcula el promedio parcial, dejando de lado la división por cero 
                float promedioParcial = (validosParcial > 0) ? (totalParcial / validosParcial) : 0f;

                // clasifica el promedio del grupo
                String estadoParcial;
                if (promedioParcial >= 600f) estadoParcial = "Demanda Alta";
                else if (promedioParcial >= 250f) estadoParcial = "Demanda Moderada";
                else estadoParcial = "Demanda Baja";

                // compara promedios entre grupos
                if (promedioParcial > mejorPromedio) { mejorPromedio = promedioParcial; idMejorGrupo = i; }
                if (promedioParcial < peorPromedio) { peorPromedio = promedioParcial; idPeorGrupo = i; }

                // muestra informe parcial del grupo
                System.out.println("\n--- INFORME PARCIAL - GRUPO #" + i + " ---");
                System.out.println("Total kWh: " + totalParcial + " | Válidos: " + validosParcial + " | Rechazados: " + rechazadosParcial);
                System.out.printf("Promedio: %.2f | Máximo: %.2f | Mínimo: %.2f | Especiales: %d%n", promedioParcial, mayorParcial, menorParcial, especialesParcial);
                System.out.println("Estado: " + estadoParcial + "\n");
            }

            // calcula promedio general y porcentajes
            float promedioGeneral = (validosTotal > 0) ? (totalGeneral / validosTotal) : 0f;
            float pctBajo = (validosTotal > 0) ? (contBajo * 100f / validosTotal) : 0f;
            float pctMod = (validosTotal > 0) ? (contModerado * 100f / validosTotal) : 0f;
            float pctAlto = (validosTotal > 0) ? (contAlto * 100f / validosTotal) : 0f;
            float pctCrit = (validosTotal > 0) ? (contCritico * 100f / validosTotal) : 0f;

            // clasifica la demanda eléctrica general
            String clasificacionGeneral;
            if (promedioGeneral >= 600f) clasificacionGeneral = "DEMANDA ELECTRICA ALTA";
            else if (promedioGeneral >= 250f) clasificacionGeneral = "DEMANDA ELECTRICA MODERADA";
            else clasificacionGeneral = "DEMANDA ELECTRICA BAJA";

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
                        System.out.println("Total: " + totalGeneral + " kWh | Válidos: " + validosTotal + " | Rechazados: " + rechazadosTotal);
                        System.out.printf("Promedio: %.2f | Máx: %.2f | Mín: %.2f | Especiales: %d%n", promedioGeneral, mayorGeneral, menorGeneral, especialesTotal);
                        System.out.printf("Porcentajes -> Bajo: %.2f%% | Moderado: %.2f%% | Alto: %.2f%% | Crítico: %.2f%%%n", pctBajo, pctMod, pctAlto, pctCrit);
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