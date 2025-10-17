package org.example;

import java.util.Scanner;

public class OperationsWithNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число a: ");
        int a = scanner.nextInt();

        System.out.print("Введите число b: ");
        int b = scanner.nextInt();

        if(a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        int sum = a + b;
        int sub = a - b; int div = a / b; int mul = a * b;
        System.out.print("Сложение: " + sum + "; " + "Вычитание: " + sub + "; " + "Деление: " + div + "; " + "Умножение: " + mul + ";");
    }
}
