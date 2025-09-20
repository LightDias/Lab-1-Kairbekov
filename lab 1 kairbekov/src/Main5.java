import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("N санын енгізіңіз: ");
        int N = scanner.nextInt();

        long factorial = 1;

        for (int i = 1; i <= N; i++) {
            factorial *= i;
        }

        System.out.println(N + " санының факториалы: " + factorial);
    }
}
