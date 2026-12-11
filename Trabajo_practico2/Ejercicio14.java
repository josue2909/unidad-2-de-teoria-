import java.util.Scanner;

public class Ejercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String respRepetir = "s"; // controla si se repite todo el sistema

        while (respRepetir.equalsIgnoreCase("s")) {
            float totalGeneral = 0f;
            int validosTotal = 0, rechazadosTotal = 0, especialesTotal = 0;
            int contCritico = 0, contBajo = 0, contNormal = 0, contAlto = 0;
            float mayorGeneral = -1f, menorGeneral = 1001f;
            float mejorPromedio = -1f, peorPromedio = 1001f;
            int idMejorGrupo = 0, idPeorGrupo = 0;

            System.out.println("Ingrese la cantidad de grupos de inventario:");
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
                    System.out.println("Grupo " + i + " - Registro " + j + "/12 (stock 0 a 1000):");
                    float stock = sc.nextFloat();


                    while (stock < 0f || stock > 1000f) {
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: fuera de rango (0 a 1000). Ingrese nuevamente:");
                        stock = sc.nextFloat();
                    }

                    // suma registros válidos y acumula unidades
                    validosParcial++;
                    validosTotal++;
                    totalParcial += stock;
                    totalGeneral += stock;

                    // actualiza máximos y mínimos parciales y generales
                    if (stock > mayorParcial) mayorParcial = stock;
                    if (stock < menorParcial) menorParcial = stock;
                    if (stock > mayorGeneral) mayorGeneral = stock;
                    if (stock < menorGeneral) menorGeneral = stock;

                    if (stock == 0f || stock == 1000f) {
                        especialesParcial++;
                        especialesTotal++;
                    }

                    // determina el nivel según grupo y stock
                    int nivel;
                    if (i <= 2) {
                        if (stock < 450f) {
                            nivel = (stock < 150f) ? 1 : 2;
                        } else {
                            nivel = (stock <= 800f) ? 3 : 4;
                        }
                    } else {
                        if (stock < 400f) {
                            nivel = (stock < 120f) ? 1 : 2;
                        } else {
                            nivel = (stock <= 750f) ? 3 : 4;
                        }
                    }

                    // clasifica el nivel y suma a su categoría
                    String clasificacion = "";
                    switch (nivel) {
                        case 1: clasificacion = "Stock crítico"; contCritico++; break;
                        case 2: clasificacion = "Stock bajo"; contBajo++; break;
                        case 3: clasificacion = "Stock normal"; contNormal++; break;
                        case 4: clasificacion = "Stock alto"; contAlto++; break;
                    }

                    // muestra aviso si el producto está agotado
                    if (stock == 0f) {
                        System.out.println("Producto agotado (0 unidades) -> " + clasificacion);
                    } else {
                        System.out.println("Clasificación: " + clasificacion);
                    }
                }

                // calcula promedio parcial evitando división por cero
                float promedioParcial = (validosParcial > 0) ? (totalParcial / validosParcial) : 0f;

                // clasifica el promedio del grupo
                String estadoParcial;
                if (promedioParcial >= 600f) estadoParcial = "Grupo Abastecido";
                else if (promedioParcial >= 250f) estadoParcial = "Grupo Moderado";
                else estadoParcial = "Grupo Crítico";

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
            float pctCritico = (validosTotal > 0) ? (contCritico * 100f / validosTotal) : 0f;
            float pctBajo = (validosTotal > 0) ? (contBajo * 100f / validosTotal) : 0f;
            float pctNormal = (validosTotal > 0) ? (contNormal * 100f / validosTotal) : 0f;
            float pctAlto = (validosTotal > 0) ? (contAlto * 100f / validosTotal) : 0f;

            // clasifica el inventario general
            String clasificacionGeneral;
            if (promedioGeneral >= 600f) clasificacionGeneral = "INVENTARIO OPTIMO";
            else if (promedioGeneral >= 250f) clasificacionGeneral = "INVENTARIO MODERADO";
            else clasificacionGeneral = "INVENTARIO CRITICO";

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
                        System.out.printf("Porcentajes -> Crítico: %.2f%% | Bajo: %.2f%% | Normal: %.2f%% | Alto: %.2f%%%n", pctCritico, pctBajo, pctNormal, pctAlto);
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