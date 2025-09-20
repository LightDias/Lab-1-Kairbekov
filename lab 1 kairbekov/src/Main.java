import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Первое число: ");
        int a = scanner.nextInt();

        System.out.print("Второе число: ");
        int b = scanner.nextInt();

        int min;
        if (a < b) {
            min = a;
        } else {
            min = b;
        }

        System.out.println("Минимальное число: " + min);
    }
}
