import java.util.Scanner;

public class Print {
    public static void main (String[] args) {
        System.out.print("Enter a text:");
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello you entered: " + sc.nextLine());
    }
    
}
