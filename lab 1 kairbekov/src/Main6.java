import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Жол енгізіңіз: ");
        String text = scanner.nextLine();


        String vowels = "AEIOUaeiouӘәІіҮүҰұӨөАаЕеИиОоЫы";

        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (vowels.indexOf(ch) != -1) {
                count++;
            }
        }

        System.out.println("Дауысты әріптердің саны: " + count);
    }
}
