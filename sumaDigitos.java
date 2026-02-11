package clever.intership;
import java.util.Scanner;

public class sumaDigitos {
    
    public static int sumaDigitos(int inputInt){
    int suma = 0;
    String num = String.valueOf(inputInt);
    for (int i = 0; i < num.length(); i++) {
            suma += Character.getNumericValue(num.charAt(i));
        }    
        return suma;
    }
     public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numTec = 999;
        System.out.println("La sumatoria de los digitos es: " + sumaDigitos(numTec));
        numTec = 9184501;
        System.out.println("La sumatoria de los digitos es: " + sumaDigitos(numTec));
        numTec = 12345;
        System.out.println("La sumatoria de los digitos es: " + sumaDigitos(numTec));
    }
    
}
