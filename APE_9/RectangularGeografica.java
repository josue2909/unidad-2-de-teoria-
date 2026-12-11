<<<<<<< HEAD
import java.util.Scanner;

public class RectangularGeografica {

    // Método de coordenas rectangulares a geograficas
    public float transformarTextoNumero(String cadena) {
        String num = "";

        for (int j = 0; j < cadena.length(); j++) {
            char c = cadena.charAt(j);
            if (Character.isDigit(c) || c == '.' || c == '-') {
                num = num + c;
            }
        }
        return Float.parseFloat(num);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RectangularGeografica rg = new RectangularGeografica();
        
        String entrada = "";
        float x = 0.0f;
        float y = 0.0f;
        String aux = "";

        System.out.println("Ingrese las coordenadas como (x, y) o escriba 'salir' para terminar:");
        entrada = sc.nextLine();

        // Estructura repetitiva mientras no ingrese 'salir'
        while (!entrada.equalsIgnoreCase("salir")) {
            aux = "";
            x = 0.0f;
            y = 0.0f;

            // Recorrer la cadena carácter por carácter (igual que en RectangularPolar)
            for (int i = 0; i < entrada.length(); i++) {
                if (entrada.charAt(i) == ',') {
                    x = rg.transformarTextoNumero(aux);
                    aux = "";
                } else {
                    aux = aux + entrada.charAt(i);
                }
            }
            y = rg.transformarTextoNumero(aux);

            // Transformación de coordenadas rectangulares (x, y) a geográficas/polares (r, ángulo)
            double radio = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
            double angulo = Math.toDegrees(Math.atan2(y, x));

            System.out.println("Coordenadas ingresadas -> X: " + x + " | Y: " + y);
            System.out.println("Coordenadas geográficas -> Distancia (r): " + radio + " | Ángulo: " + angulo + "°");
            System.out.println("--------------------------------------------------");

            // Solicitar nuevamente en cada repetición (sin guardar historial)
            System.out.println("Ingrese las coordenadas como (x, y) o escriba 'salir' para terminar:");
            entrada = sc.nextLine();
        }

        System.out.println("Programa finalizado.");
        sc.close();
    }
=======
import java.util.Scanner;

public class RectangularGeografica {

    // Método de coordenas rectangulares a geograficas
    public float transformarTextoNumero(String cadena) {
        String num = "";

        for (int j = 0; j < cadena.length(); j++) {
            char c = cadena.charAt(j);
            if (Character.isDigit(c) || c == '.' || c == '-') {
                num = num + c;
            }
        }
        return Float.parseFloat(num);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RectangularGeografica rg = new RectangularGeografica();
        
        String entrada = "";
        float x = 0.0f;
        float y = 0.0f;
        String aux = "";

        System.out.println("Ingrese las coordenadas como (x, y) o escriba 'salir' para terminar:");
        entrada = sc.nextLine();

        // Estructura repetitiva mientras no ingrese 'salir'
        while (!entrada.equalsIgnoreCase("salir")) {
            aux = "";
            x = 0.0f;
            y = 0.0f;

            // Recorrer la cadena carácter por carácter (igual que en RectangularPolar)
            for (int i = 0; i < entrada.length(); i++) {
                if (entrada.charAt(i) == ',') {
                    x = rg.transformarTextoNumero(aux);
                    aux = "";
                } else {
                    aux = aux + entrada.charAt(i);
                }
            }
            y = rg.transformarTextoNumero(aux);

            // Transformación de coordenadas rectangulares (x, y) a geográficas/polares (r, ángulo)
            double radio = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
            double angulo = Math.toDegrees(Math.atan2(y, x));

            System.out.println("Coordenadas ingresadas -> X: " + x + " | Y: " + y);
            System.out.println("Coordenadas geográficas -> Distancia (r): " + radio + " | Ángulo: " + angulo + "°");
            System.out.println("--------------------------------------------------");

            // Solicitar nuevamente en cada repetición (sin guardar historial)
            System.out.println("Ingrese las coordenadas como (x, y) o escriba 'salir' para terminar:");
            entrada = sc.nextLine();
        }

        System.out.println("Programa finalizado.");
        sc.close();
    }
>>>>>>> master
}