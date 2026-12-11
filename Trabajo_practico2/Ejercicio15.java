import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String respRepetir = "s"; // controla si se repite todo el sistema

        while (respRepetir.equalsIgnoreCase("s")) {
            float totalGeneral = 0f;
            int validosTotal = 0, rechazadosTotal = 0, especialesTotal = 0;
            int contBajo = 0, contMedio = 0, contAlto = 0, contPremium = 0;
            float mayorGeneral = -1f, menorGeneral = 10001f;
            float mejorPromedio = -1f, peorPromedio = 10001f;
            int idMejorGrupo = 0, idPeorGrupo = 0;

            System.out.println("Ingrese la cantidad de grupos de cuentas:");
            int cantGrupos = sc.nextInt();

            while (cantGrupos <= 0) {
                System.out.println("Error: debe ser mayor a 0. Ingrese nuevamente:");
                cantGrupos = sc.nextInt();
            }

            // recorre cada grupo
            for (int i = 1; i <= cantGrupos; i++) {
                float totalParcial = 0f;
                int validosParcial = 0, rechazadosParcial = 0, especialesParcial = 0;
                float mayorParcial = -1f, menorParcial = 10001f;

                // recorre los 12 registros del grupo
                for (int j = 1; j <= 12; j++) {
                    System.out.println("Grupo " + i + " - Registro " + j + "/12 (saldo 0 a 10000):");
                    float saldo = sc.nextFloat();

                    while (saldo < 0f || saldo > 10000f) {
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: fuera de rango (0 a 10000). Ingrese nuevamente:");
                        saldo = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += saldo;
                    totalGeneral += saldo;

                    // actualiza máximos y mínimos parciales y generales
                    if (saldo > mayorParcial) mayorParcial = saldo;
                    if (saldo < menorParcial) menorParcial = saldo;
                    if (saldo > mayorGeneral) mayorGeneral = saldo;
                    if (saldo < menorGeneral) menorGeneral = saldo;

                    // cuenta saldos en los límites 0 o 10000
                    if (saldo == 0f || saldo == 10000f) {
                        especialesParcial++;
                        especialesTotal++;
                    }

                    // determina el nivel según grupo y saldo
                    int nivel;
                    if (i <= 2) {
                        if (saldo < 4000f) {
                            nivel = (saldo < 1000f) ? 1 : 2;
                        } else {
                            nivel = (saldo <= 8000f) ? 3 : 4;
                        }
                    } else {
                        if (saldo < 3500f) {
                            nivel = (saldo < 800f) ? 1 : 2;
                        } else {
                            nivel = (saldo <= 7500f) ? 3 : 4;
                        }
                    }

                    // clasifica el nivel y suma a su categoría
                    String clasificacion = "";
                    switch (nivel) {
                        case 1: clasificacion = "Saldo bajo"; contBajo++; break;
                        case 2: clasificacion = "Saldo medio"; contMedio++; break;
                        case 3: clasificacion = "Saldo alto"; contAlto++; break;
                        case 4: clasificacion = "Saldo premium"; contPremium++; break;
                    }

                    // muestra aviso si alcanzó el límite máximo de cuenta
                    if (saldo == 10000f) {
                        System.out.println("Límite máximo de cuenta ($10000) -> " + clasificacion);
                    } else {
                        System.out.println("Clasificación: " + clasificacion);
                    }
                }

                // calcula promedio parcial evitando división por cero, si no hay varios incovenientes 
                float promedioParcial = (validosParcial > 0) ? (totalParcial / validosParcial) : 0f;

                // clasifica el promedio del grupo
                String estadoParcial;
                if (promedioParcial >= 6000f) estadoParcial = "Cartera Alta";
                else if (promedioParcial >= 2000f) estadoParcial = "Cartera Moderada";
                else estadoParcial = "Cartera Baja";

                // compara promedios entre grupos
                if (promedioParcial > mejorPromedio) { mejorPromedio = promedioParcial; idMejorGrupo = i; }
                if (promedioParcial < peorPromedio) { peorPromedio = promedioParcial; idPeorGrupo = i; }

                // muestra informe parcial del grupo
                System.out.println("\n--- INFORME PARCIAL - GRUPO #" + i + " ---");
                System.out.println("Total saldos: $" + totalParcial + " | Válidos: " + validosParcial + " | Rechazados: " + rechazadosParcial);
                System.out.printf("Promedio: %.2f | Máximo: %.2f | Mínimo: %.2f | Especiales: %d%n", promedioParcial, mayorParcial, menorParcial, especialesParcial);
                System.out.println("Estado: " + estadoParcial + "\n");
            }

            // calcula promedio general y porcentajes
            float promedioGeneral = (validosTotal > 0) ? (totalGeneral / validosTotal) : 0f;
            float pctBajo = (validosTotal > 0) ? (contBajo * 100f / validosTotal) : 0f;
            float pctMedio = (validosTotal > 0) ? (contMedio * 100f / validosTotal) : 0f;
            float pctAlto = (validosTotal > 0) ? (contAlto * 100f / validosTotal) : 0f;
            float pctPrem = (validosTotal > 0) ? (contPremium * 100f / validosTotal) : 0f;

            // clasifica la cartera bancaria general
            String clasificacionGeneral;
            if (promedioGeneral >= 6000f) clasificacionGeneral = "CARTERA BANCARIA ALTA";
            else if (promedioGeneral >= 2000f) clasificacionGeneral = "CARTERA BANCARIA MODERADA";
            else clasificacionGeneral = "CARTERA BANCARIA BAJA";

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
                        System.out.println("Total: $" + totalGeneral + " | Válidos: " + validosTotal + " | Rechazados: " + rechazadosTotal);
                        System.out.printf("Promedio: %.2f | Máx: %.2f | Mín: %.2f | Especiales: %d%n", promedioGeneral, mayorGeneral, menorGeneral, especialesTotal);
                        System.out.printf("Porcentajes -> Bajo: %.2f%% | Medio: %.2f%% | Alto: %.2f%% | Premium: %.2f%%%n", pctBajo, pctMedio, pctAlto, pctPrem);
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