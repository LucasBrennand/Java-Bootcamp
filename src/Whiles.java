import java.util.Scanner;

public class Whiles {
    public void inputName() {
        Scanner scanner = new Scanner(System.in);
        String name = "";

        while(name.isEmpty()){
            System.out.println("Enter your name");
            name = scanner.nextLine();
        }

        System.out.println("Hello "+name);
    }
}
