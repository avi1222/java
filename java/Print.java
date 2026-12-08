import java.util.Scanner;

public class Print {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a text: ");
        String input = sc.nextLine();
        
        System.out.println("Hello you entered: " + input);
        
        sc.close();
    }
}
