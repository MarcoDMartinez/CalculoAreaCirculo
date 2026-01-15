import java.util.Scanner;

public class CalculoRadio {
    public static void main(String[] args) {

        final double PI = 3.14;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Menú de calculo de Área de un circulo.");
        System.out.println(" ");

        System.out.println("Escribe el valor del radio de tu circulo: ");
        float radio = scanner.nextFloat();

        double resultado = PI * (radio*radio);

        System.out.println("Resultado Del Area: "+resultado);
        System.out.println(" ");
        System.out.println("Reinicia el programa para volver a utilizar.");
    
}
}