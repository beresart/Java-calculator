import java.util.Scanner;

public class Main {
    //  record InputResult(int num1, int num2, char sign) {} pro budouci upgrade (struct)
    public static void main(String[] args) {
        System.out.println("Hello, this is calculator");

        System.out.println("Write the first int number:");
        int num1 = ReadNumber(); //Nacitame 1 cislo

        System.out.println("Choose: +,-,*,/");
        char sign = ReadChar();
        boolean IsSign = InputControl(sign);
        if (!IsSign) {
            PrintError(1);
            System.exit(1);
        }
        System.out.println("Write the second int number:");
        int num2 = ReadNumber();
        int result;

        switch (sign) {
            case '+':
                result = CalculateSum(num1, num2);
                PrintResult(result);
                break;
            case '-':
                result = CalculateDiff(num1, num2);
                PrintResult(result);
                break;
            case '*':
                result = CalculateMult(num1, num2);
                PrintResult(result);
                break;
            case '/':
                result = CalculateProd(num1, num2);
                PrintResult(result);
                break;
        }
    }
    private static char ReadChar() {
        Scanner input = new Scanner(System.in);
        char InputChar = input.next().charAt(0);
        return InputChar;
    }
    private static int ReadNumber() {
        Scanner input = new Scanner(System.in);
        if (!input.hasNextInt()) { // Zkontroluju jestli to vubec je int
            PrintError(2);
            System.exit(2);
        }
        int InputNumber = input.nextInt();
        return InputNumber;
    }

    private static boolean InputControl(char signature) {
        if (signature == '-' || signature == '+' || signature == '*' || signature == '/') {
            return true;
        } else {
            return false;
        }
    }
    private static int CalculateSum(int a, int b) {
        int result = a + b;
        return result;
    }
    private static int CalculateDiff(int a, int b) {
        int result = a - b;
        return result;
    }
    private static int CalculateMult(int a, int b) {
        int result = a * b;
        return result;
    }
    private static int CalculateProd(int a, int b) {
        int result = 0;
        if (b != 0) {
            result = a / b;
        } else {
            System.out.println("Num2 ne muze byt 0!!");
            System.exit(3);
        }
        return result;
    }
    private static void PrintResult(int res){
        System.out.printf("Result: %d", res);
    }
    private static void PrintError(int ret){
        switch (ret) {
            case 1:
                System.out.println("Chyba pri vyberu + or - or * or / !!!");
                break;
            case 2:
                System.out.println("Chyba pri nacitani  cisla!");
                break;
        }
    }
}