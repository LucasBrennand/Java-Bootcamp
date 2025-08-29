import java.util.Scanner;

public class Switch {
    public double calculator(double number1, double number2){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the arithmetic symbol");
        String option = scanner.nextLine();
        switch (option) {
            case "+":
                return number1 + number2;
            case  "-":
                return number1 - number2;
            case "*":
                return number1 * number2;
            case  "/":
                return number1 / number2;
            default:
                System.out.println("Error");
        }
        scanner.close();
        return 0;
    }


}
