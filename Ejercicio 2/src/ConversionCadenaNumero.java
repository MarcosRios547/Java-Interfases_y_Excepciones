import java.util.Scanner;

public class ConversionCadenaNumero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese un numero: ");
            String texto = sc.nextLine();

            int numero = Integer.parseInt(texto);

            System.out.println("El numero ingresado es: " + numero);

        } catch (NumberFormatException e) {
            System.out.println("Error: la cadena no es un numero valido.");
        }
    }
}
