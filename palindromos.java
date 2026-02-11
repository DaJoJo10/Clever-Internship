package clever.intership;
import java.util.Scanner;

public class palindromos {
     public static boolean esPalindromo(String inputStr) {
        int left = 0;
        int right = inputStr.length() - 1;
        
        while (left < right) {
            if (inputStr.charAt(left) != inputStr.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    
    public static void main(String[] args) {
        System.out.println("aabaa es palindromo? :"+esPalindromo("aabaa"));
        System.out.println("abac es palindromo? :"+esPalindromo("abac"));
        System.out.println("salas es palindromo? :"+esPalindromo("salas"));
    }
}
