import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String respRepetir = "s"; // controla si se repite todo el sistema

        while (respRepetir.equalsIgnoreCase("s")) {
            float totalGeneral = 0f;
            int validosTotal = 0, rechazadosTotal = 0, especialesTotal = 0;
            int contCorta = 0, contMedia = 0, contLarga = 0, contExtensa = 0;
            float mayorGeneral = -1f, menorGeneral = 501f;
            float mejorPromedio = -1f, peorPromedio = 501f;
            int idMejorGrupo = 0, idPeorGrupo = 0;

            System.out.println("Ingrese la cantidad de grupos de unidades de transporte:");
            int cantGrupos = sc.nextInt();

            while (cantGrupos <= 0) {
                System.out.println("Error: debe ser mayor a 0. Ingrese nuevamente:");
                cantGrupos = sc.nextInt();
            }

            // recorre cada grupo
            for (int i = 1; i <= cantGrupos; i++) {
                float totalParcial = 0f;
                int validosParcial = 0, rechazadosParcial = 0, especialesParcial = 0;
                float mayorParcial = -1f, menorParcial = 501f;

                // recorre los 12 registros del grupo
                for (int j = 1; j <= 12; j++) {
                    System.out.println("Grupo " + i + " - Registro " + j + "/12 (distancia km 1 a 500):");
                    float dist = sc.nextFloat();

                    while (dist < 1f || dist > 500f) {
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: fuera de rango (1 a 500). Ingrese nuevamente:");
                        dist = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += dist;
                    totalGeneral += dist;

                    // actualiza máximos y mínimos parciales y generales
                    if (dist > mayorParcial) mayorParcial = dist;
                    if (dist < menorParcial) menorParcial = dist;
                    if (dist > mayorGeneral) mayorGeneral = dist;
                    if (dist < menorGeneral) menorGeneral = dist;

                    // cuenta distancias en los límites 1 o 500 km
                    if (dist == 1f || dist == 500f) {
                        especialesParcial++;
                        especialesTotal++;
                    }

                    // determina el nivel según grupo y distancia
                    int nivel;
                    if (i <= 2) {
                        if (dist < 200f) {
                            nivel = (dist < 50f) ? 1 : 2;
                        } else {
                            nivel = (dist <= 380f) ? 3 : 4;
                        }
                    } else {
                        if (dist < 180f) {
                            nivel = (dist < 40f) ? 1 : 2;
                        } else {
                            nivel = (dist <= 350f) ? 3 : 4;
                        }
                    }

                    // clasifica el nivel y suma a su categoría
                    String clasificacion = "";
                    switch (nivel) {
                        case 1: clasificacion = "Ruta corta"; contCorta++; break;
                        case 2: clasificacion = "Ruta media"; contMedia++; break;
                        case 3: clasificacion = "Ruta larga"; contLarga++; break;
                        case 4: clasificacion = "Ruta extensa"; contExtensa++; break;
                    }

                    // muestra aviso si alcanzó el recorrido máximo
                    if (dist == 500f) {
                        System.out.println("Recorrido máximo (500 km) -> " + clasificacion);
                    } else {
                        System.out.println("Clasificación: " + clasificacion);
                    }
                }

                // calcula promedio parcial, evita cuando se divide por cero 
                float promedioParcial = (validosParcial > 0) ? (totalParcial / validosParcial) : 0f;

                // clasifica el promedio del grupo
                String estadoParcial;
                if (promedioParcial >= 300f) estadoParcial = "Operación Intensiva";
                else if (promedioParcial >= 100f) estadoParcial = "Operación Moderada";
                else estadoParcial = "Operación Ligera";

                // compara promedios entre grupos
                if (promedioParcial > mejorPromedio) { mejorPromedio = promedioParcial; idMejorGrupo = i; }
                if (promedioParcial < peorPromedio) { peorPromedio = promedioParcial; idPeorGrupo = i; }

                // muestra informe parcial del grupo
                System.out.println("\n--- INFORME PARCIAL - GRUPO #" + i + " ---");
                System.out.println("Total km: " + totalParcial + " | Válidos: " + validosParcial + " | Rechazados: " + rechazadosParcial);
                System.out.printf("Promedio: %.2f | Máximo: %.2f | Mínimo: %.2f | Especiales: %d%n", promedioParcial, mayorParcial, menorParcial, especialesParcial);
                System.out.println("Estado: " + estadoParcial + "\n");
            }

            // calcula promedio general y porcentajes
            float promedioGeneral = (validosTotal > 0) ? (totalGeneral / validosTotal) : 0f;
            float pctCorta = (validosTotal > 0) ? (contCorta * 100f / validosTotal) : 0f;
            float pctMedia = (validosTotal > 0) ? (contMedia * 100f / validosTotal) : 0f;
            float pctLarga = (validosTotal > 0) ? (contLarga * 100f / validosTotal) : 0f;
            float pctExt = (validosTotal > 0) ? (contExtensa * 100f / validosTotal) : 0f;

            // clasifica la operación de transporte general
            String clasificacionGeneral;
            if (promedioGeneral >= 300f) clasificacionGeneral = "OPERACION DE TRANSPORTE INTENSIVA";
            else if (promedioGeneral >= 100f) clasificacionGeneral = "OPERACION DE TRANSPORTE MODERADA";
            else clasificacionGeneral = "OPERACION DE TRANSPORTE LIGERA";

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
                        System.out.println("Total: " + totalGeneral + " km | Válidos: " + validosTotal + " | Rechazados: " + rechazadosTotal);
                        System.out.printf("Promedio: %.2f | Máx: %.2f | Mín: %.2f | Especiales: %d%n", promedioGeneral, mayorGeneral, menorGeneral, especialesTotal);
                        System.out.printf("Porcentajes -> Corta: %.2f%% | Media: %.2f%% | Larga: %.2f%% | Extensa: %.2f%%%n", pctCorta, pctMedia, pctLarga, pctExt);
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