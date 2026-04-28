import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Сан енгізіңіз: ");

        if (input.hasNextInt()) {
            int number = input.nextInt();

            if (number % 2 == 0) {
                System.out.println("Жұп сан");
            } else {
                System.out.println("Тақ сан");
            }
        } else {
            System.out.println("Қате! Бүтін сан енгізіңіз.");
        }

        input.close();
    }
}
