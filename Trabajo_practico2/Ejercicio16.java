import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String respRepetir = "s"; // controla si se repite todo el sistema

        while (respRepetir.equalsIgnoreCase("s")) {
            float totalGeneral = 0f;
            int validosTotal = 0, rechazadosTotal = 0, especialesTotal = 0;
            int contBajo = 0, contMedio = 0, contAlto = 0, contSobresaliente = 0;
            float mayorGeneral = -1f, menorGeneral = 2001f;
            float mejorPromedio = -1f, peorPromedio = 2001f;
            int idMejorGrupo = 0, idPeorGrupo = 0;

            System.out.println("Ingrese la cantidad de grupos de producción:");
            int cantGrupos = sc.nextInt();

            while (cantGrupos <= 0) {
                System.out.println("Error: debe ser mayor a 0. Ingrese nuevamente:");
                cantGrupos = sc.nextInt();
            }

            // recorre cada grupo
            for (int i = 1; i <= cantGrupos; i++) {
                float totalParcial = 0f;
                int validosParcial = 0, rechazadosParcial = 0, especialesParcial = 0;
                float mayorParcial = -1f, menorParcial = 2001f;

                // recorre los 12 registros del grupo
                for (int j = 1; j <= 12; j++) {
                    System.out.println("Grupo " + i + " - Registro " + j + "/12 (producción 10 a 2000):");
                    float prod = sc.nextFloat();

                    while (prod < 10f || prod > 2000f) {
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: fuera de rango (10 a 2000). Ingrese nuevamente:");
                        prod = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += prod;
                    totalGeneral += prod;

                    // actualiza máximos y mínimos parciales y generales
                    if (prod > mayorParcial) mayorParcial = prod;
                    if (prod < menorParcial) menorParcial = prod;
                    if (prod > mayorGeneral) mayorGeneral = prod;
                    if (prod < menorGeneral) menorGeneral = prod;

                    // cuenta registros en los límites 10 o 2000
                    if (prod == 10f || prod == 2000f) {
                        especialesParcial++;
                        especialesTotal++;
                    }

                    // determina el nivel según grupo y producción
                    int nivel;
                    if (i <= 2) {
                        if (prod < 900f) {
                            nivel = (prod < 400f) ? 1 : 2;
                        } else {
                            nivel = (prod <= 1500f) ? 3 : 4;
                        }
                    } else {
                        if (prod < 800f) {
                            nivel = (prod < 350f) ? 1 : 2;
                        } else {
                            nivel = (prod <= 1400f) ? 3 : 4;
                        }
                    }

                    // clasifica el nivel y suma a su categoría
                    String clasificacion = "";
                    switch (nivel) {
                        case 1: clasificacion = "Producción baja"; contBajo++; break;
                        case 2: clasificacion = "Producción media"; contMedio++; break;
                        case 3: clasificacion = "Producción alta"; contAlto++; break;
                        case 4: clasificacion = "Producción sobresaliente"; contSobresaliente++; break;
                    }

                    // muestra aviso si alcanzó la capacidad máxima
                    if (prod == 2000f) {
                        System.out.println("Capacidad máxima alcanzada (2000) -> " + clasificacion);
                    } else {
                        System.out.println("Clasificación: " + clasificacion);
                    }
                }

                // calcula promedio parcial, evita cuando se divide por cero 
                float promedioParcial = (validosParcial > 0) ? (totalParcial / validosParcial) : 0f;

                // clasifica el promedio del grupo
                String estadoParcial;
                if (promedioParcial >= 1300f) estadoParcial = "Grupo Alta Productividad";
                else if (promedioParcial >= 700f) estadoParcial = "Grupo Productividad Media";
                else estadoParcial = "Grupo Baja Productividad";

                // compara promedios entre grupos
                if (promedioParcial > mejorPromedio) { mejorPromedio = promedioParcial; idMejorGrupo = i; }
                if (promedioParcial < peorPromedio) { peorPromedio = promedioParcial; idPeorGrupo = i; }

                // muestra informe parcial del grupo
                System.out.println("\n--- INFORME PARCIAL - GRUPO #" + i + " ---");
                System.out.println("Total unidades: " + totalParcial + " | Válidos: " + validosParcial + " | Rechazados: " + rechazadosParcial);
                System.out.printf("Promedio: %.2f | Máximo: %.2f | Mínimo: %.2f | Especiales: %d%n", promedioParcial, mayorParcial, menorParcial, especialesParcial);
                System.out.println("Estado: " + estadoParcial + "\n");
            }

            // calcula promedio general y porcentajes
            float promedioGeneral = (validosTotal > 0) ? (totalGeneral / validosTotal) : 0f;
            float pctBajo = (validosTotal > 0) ? (contBajo * 100f / validosTotal) : 0f;
            float pctMedio = (validosTotal > 0) ? (contMedio * 100f / validosTotal) : 0f;
            float pctAlto = (validosTotal > 0) ? (contAlto * 100f / validosTotal) : 0f;
            float pctSob = (validosTotal > 0) ? (contSobresaliente * 100f / validosTotal) : 0f;

            // clasifica la producción general
            String clasificacionGeneral;
            if (promedioGeneral >= 1300f) clasificacionGeneral = "PRODUCCION INDUSTRIAL SOBRESALIENTE";
            else if (promedioGeneral >= 700f) clasificacionGeneral = "PRODUCCION INDUSTRIAL MODERADA";
            else clasificacionGeneral = "PRODUCCION INDUSTRIAL DEFICIENTE";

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