package Giris;

import java.util.Scanner;

public class HesapMakinesi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1, number2;
        int result;
        int operation;
        System.out.print("Enter the first number: ");
        number1 = input.nextInt();
        System.out.print("Enter the second number: ");
        number2 = input.nextInt();
        System.out.print("For the operation of Addition        press 1");
        System.out.print("For the operation of Subtraction     press 2");
        System.out.print("For the operation of Multiplication  press 3");
        System.out.print("For the operation of Division        press 4");
        operation = input.nextInt();
        switch (operation) {
            case 1:
                result = number1 + number2;
                System.out.println(result);
                break;
            case 2:
                result = number1 - number2;
                System.out.println(result);
                break;
            case 3:
                result = number1 * number2;
                System.out.println(result);
                break;
            case 4:
                result = number1 / number2;
                System.out.println(result);
                break;
            default:
                System.out.println("Invalid operation, please try again");

        }


    }
}
