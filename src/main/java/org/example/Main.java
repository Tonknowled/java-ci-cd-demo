package org.example;  // ИЗМЕНИТЬ с com.example на org.example

public class Main {
    public static void main(String[] args) {
        System.out.println("CI/CD Demo Application");
        Calculator calculator = new Calculator();

        System.out.println("5 + 3 = " + calculator.add(5, 3));
        System.out.println("10 - 4 = " + calculator.subtract(10, 4));
    }
}