import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("N санын енгізіңіз: ");
        int N = scanner.nextInt();

        System.out.println(N + " саны үшін көбейту кестесі:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(N + " x " + i + " = " + (N * i));
        }
    }
}
