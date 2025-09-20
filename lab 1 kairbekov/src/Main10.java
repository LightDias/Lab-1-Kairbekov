import java.util.Scanner;

public class Main10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Массив элементтерін бос орын арқылы енгізіңіз: ");
        String line = scanner.nextLine();
        String[] parts = line.split("\\s+");
        int[] numbers = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i]);
        }

        System.out.print("Ізделетін санды енгізіңіз (X): ");
        int X = scanner.nextInt();

        boolean found = false;
        for (int num : numbers) {
            if (num == X) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(X + " саны массивтің ішінде бар.");
        } else {
            System.out.println(X + " саны массивте жоқ.");
        }
    }
}
