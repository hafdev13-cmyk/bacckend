
import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        Addition addition = new Addition();
        addition.add();
        addition.subtract();

        ArrayPrint arrayPrint = new ArrayPrint();
        arrayPrint.printArray();

        Multiplication multiplication = new Multiplication();
        multiplication.multiply();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("\nEnter your name: ");
            String name = scanner.nextLine();
            System.out.println("Hello, " + name + "!");
        }
    }
}

class Addition {
    public void add() {
        int a = 5;
        int b = 10;
        int sum = a + b;
        String goal = "backend engineering";
        System.out.println("Sum: " + sum + " goal: " + goal);
    }

    public void subtract() {
        int a = 10;
        int b = 5;
        int difference = a - b;
        System.out.println("Difference: " + difference);
    }
}

class ArrayPrint {
    public void printArray() {
        int[] arr = {1, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}

class Multiplication {
    public void multiply() {
        int a = 5;
        int b = 10;
        int product = a * b;
        System.out.println("Product: " + product);
    }
}