
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Добре дошли в кафе машината ===");
            System.out.println("1. Еспресо - 1.50 лв");
            System.out.println("2. Капучино - 2.00 лв");
            System.out.println("3. Лате - 2.50 лв");
            System.out.println("4. Горещ шоколад - 3.00 лв");
            System.out.println("5. Чай - 1.20 лв");
            System.out.println("6. Мляко с какао - 2.20 лв");
            System.out.println("7. Мокачино - 2.80 лв");
            System.out.println("8. Макиато - 2.30 лв");
            System.out.println("9. Изход");
            System.out.print("Моля, изберете напитка (1-9): ");

            int choice = scanner.nextInt();
            double price = 0.0;
            String drinkName = "";

            switch (choice) {
                case 1 -> { drinkName = "Еспресо"; price = 1.50; }
                case 2 -> { drinkName = "Капучино"; price = 2.00; }
                case 3 -> { drinkName = "Лате"; price = 2.50; }
                case 4 -> { drinkName = "Горещ шоколад"; price = 3.00; }
                case 5 -> { drinkName = "Чай"; price = 1.20; }
                case 6 -> { drinkName = "Мляко с какао"; price = 2.20; }
                case 7 -> { drinkName = "Мокачино"; price = 2.80; }
                case 8 -> { drinkName = "Макиато"; price = 2.30; }
                case 9 -> {
                    System.out.println("Благодаря, приятен ден!");
                    running = false;
                    continue;
                }
                default -> {
                    System.out.println("Невалиден избор. Опитайте отново.");
                    continue;
                }
            }

            System.out.printf("Избрахте: %s. Цена: %.2f лв%n", drinkName, price);
            System.out.print("Въведете сума: ");
            double money = scanner.nextDouble();

            // Ако парите не достигат, позволяваме добавяне
            while (money < price) {
                double missing = price - money;
                System.out.printf("Недостатъчна сума! Не достигат %.2f лв.%n", missing);
                System.out.print("Добавете още пари: ");
                double more = scanner.nextDouble();
                money += more;
            }

            // Когато сумата е достатъчна
            if (money == price) {
                System.out.printf("Благодаря! Вземете вашето %s.%n", drinkName);
            } else {
                double change = money - price;
                System.out.printf("Благодаря! Вземете вашето %s и рестото: %.2f лв.%n", drinkName, change);
            }

            // Питаме дали иска друга напитка
            System.out.println("----------------------------------");
            System.out.print("Желаете ли друга напитка? (да/не): ");
            scanner.nextLine(); // изчистване на буфера
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("да")) {
                System.out.println("\nИзберете друга напитка:");
            } else {
                System.out.println("Благодаря, приятен ден!");
                running = false;
            }
        }

        scanner.close();
    }
}
