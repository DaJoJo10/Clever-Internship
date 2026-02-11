package clever.intership;

public class ordenamiento {
        public static int[] integerSort(int[] inputArray) {
        int[] resultado = new int[inputArray.length];
        for (int i = 0; i < inputArray.length; i++) {
            resultado[i] = inputArray[i];
        }
        int n = resultado.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (resultado[j] > resultado[j + 1]) {
                    int temp = resultado[j];
                    resultado[j] = resultado[j + 1];
                    resultado[j + 1] = temp;
                }
            }
        }
        return resultado;
    }
    public static void main(String[] args) {
        int[] inputArray = {5, -2, 10, 0, 3, -7};
        int[] sortedArray = integerSort(inputArray);
        System.out.print("El orden correcto de 5, -2, 10, 0, 3, -7 es: [");
        for (int i = 0; i < sortedArray.length; i++) {
            System.out.print(sortedArray[i]);
            if (i < sortedArray.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
