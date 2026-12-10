import java.util.*;


public class arrays{ 
    public static void main(String[] args)
    {
    Scanner scan = new Scanner(System.in);
    int[] marks = new int[5];
    
    System.out.println("Enter any 5 values");

    for(int i=0; i<5; i++)
    {
    marks[i] = scan.nextInt(); //Input        
    }

    System.out.println("The values are: ");
    
    for(int i =0; i<5; i++)
    {
        System.out.println(marks[i]); //Output
    }
    scan.close();
}
}