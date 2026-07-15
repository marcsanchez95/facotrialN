public class Main {
    public static void main(String[] args) {

        int number = 13;
        factorialN(number);

    }
    public static void factorialN(int n) {
        if (n >= 13) {
            System.out.println("No se puede calcular un numero tan alto con esta memoria");
        }else if (n <=0) {
                System.out.println("resultado indefinido, se necesita un numero entero positivo");
        } else {
            int result = n;
            int iteratingN = n;

            for (int i = 0; i < n - 1; i++) {
                iteratingN--;
                result = result * iteratingN;

            }
            System.out.println(result);
        }
    }
}