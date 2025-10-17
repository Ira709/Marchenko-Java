package secondprogram;

import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первую строку: ");
        String a = scanner.nextLine();

        System.out.print("Введите вторую строку: ");
        String b = scanner.nextLine();

        if (a.equalsIgnoreCase(b)) {
            System.out.println("Строки равны (без учета регистра)");
        } else {
            System.out.println("Строки не равны");
        }
    }
}