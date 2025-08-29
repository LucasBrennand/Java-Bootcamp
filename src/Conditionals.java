import java.util.Scanner;

public class Conditionals {
    public void hasDriversLicence(){
        Scanner scanner = new Scanner(System.in);
        int age;
        System.out.println("Enter your age");
        age = scanner.nextInt();

        if (age >= 18){
            System.out.println("Do you have a drivers license? Yes or No");
            String hasDriversLicense = scanner.next();
            if (hasDriversLicense.equalsIgnoreCase("yes")){
                System.out.println("You are over 18 years old and have a drivers license");
            }
            else if(hasDriversLicense.equalsIgnoreCase("no")){
                System.out.println("You are over 18 years old HOWEVER don't have a drivers license");
            }
            else {
                System.out.println("Error");
            }
        }
        else {
            System.out.println("You are underaged");
        }
    }
}
