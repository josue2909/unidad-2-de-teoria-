import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String opcion = "S"; 

        while (opcion.equalsIgnoreCase("S")) { // repite si elige "S"
            float totalGeneral = 0;
            int validosTotal = 0;
            int rechazadosTotal = 0;
            int contBajo = 0, contMedio = 0, contAlto = 0, contPremium = 0;
            float mayorValor = -1;
            float menorValor = 10001; 

            System.out.println("Ingrese la cantidad de clientes a procesar:");
            int cantClientes = sc.nextInt();

            while (cantClientes <= 0) { // debe tener al menos un cliente
                System.out.println("Error: la cantidad debe ser mayor a 0. Ingrese nuevamente:");
                cantClientes = sc.nextInt();
            }

            for (int i = 1; i <= cantClientes; i++) {
                float totalParcial = 0;
                int validosParcial = 0;
                int rechazadosParcial = 0;

                for (int j = 1; j <= 12; j++) { 
                    System.out.println("Ingrese el saldo en dólares (0 a 10000) - Registro " + j + "/12:");
                    float saldo = sc.nextFloat();

                    while (saldo < 0 || saldo > 10000) { 
                        rechazadosParcial++;
                        rechazadosTotal++;
                        System.out.println("Operación incorrecta: saldo fuera de rango (0 a 10000). Ingrese nuevamente:");
                        saldo = sc.nextFloat();
                    }

                    validosParcial++;
                    validosTotal++;
                    totalParcial += saldo;
                    totalGeneral += saldo;

                    if (saldo > mayorValor) { 
                        mayorValor = saldo;
                    }

                    if (saldo < menorValor) { 
                        menorValor = saldo;
                    }

                    int nivel;
                    if (saldo < 5000) {
                        if (saldo < 1000) {
                            nivel = 1;
                        } else {
                            nivel = 2;
                        }
                    } else {
                        if (saldo < 8000) {
                            nivel = 3;
                        } else {
                            nivel = 4;
                        }
                    }

                    String clasificacionRegistro = "";
                    switch (nivel) { // clasifica según nivel
                        case 1:
                            clasificacionRegistro = "Saldo bajo";
                            contBajo++;
                            break;
                        case 2:
                            clasificacionRegistro = "Saldo medio";
                            contMedio++;
                            break;
                        case 3:
                            clasificacionRegistro = "Saldo alto";
                            contAlto++;
                            break;
                        case 4:
                            clasificacionRegistro = "Saldo premium";
                            contPremium++;
                            break;
                    }

                    if (saldo == 10000) {
                        System.out.println("Saldo en límite máximo - Clasificación: " + clasificacionRegistro);
                    } else {
                        System.out.println("Clasificación del registro: " + clasificacionRegistro);
                    }
                }

                float promedioParcial = totalParcial / validosParcial; // promedio del cliente
                System.out.println("Cliente " + i + " -> Total saldo: $" + totalParcial
                        + " | Promedio: $" + promedioParcial
                        + " | Rechazados: " + rechazadosParcial);
            }

            float promedioGeneral = totalGeneral / validosTotal; // promedio general
            String clasificacionFinal;

            if (promedioGeneral >= 6000) {
                clasificacionFinal = "Cartera Bancaria Alta";
            } else if (promedioGeneral >= 2000) {
                clasificacionFinal = "Cartera Bancaria Moderada";
            } else {
                clasificacionFinal = "Cartera Bancaria Baja";
            }

            System.out.println("=== INFORME FINAL ===");
            System.out.println("Total procesado ($): " + totalGeneral);
            System.out.println("Registros válidos: " + validosTotal);
            System.out.println("Registros rechazados: " + rechazadosTotal);
            System.out.println("Promedio general ($): " + promedioGeneral);
            System.out.println("Mayor valor ($): " + mayorValor);
            System.out.println("Menor valor ($): " + menorValor);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("¿Desea repetir la operación? (S/N):");
            opcion = sc.next(); 
        }

        sc.close(); 
    }
}