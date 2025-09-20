import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Сан енгізіңіз: ");
        int number = scanner.nextInt();

        if (number % 2 == 0) {
            System.out.println("Сан жұп");
        } else {
            System.out.println("Сан тақ");
        }
    }
}
