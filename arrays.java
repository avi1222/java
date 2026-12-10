import java.util.*;


public class arrays{ 
    public static void main(String[] args)
    {
    Scanner scan = new Scanner(System.in);
    double[] marks = new double[4];
    
    System.out.println("Enter any 4 values");

    for(int i=0; i<4; i++)
    {
    marks[i] = scan.nextInt(); //Input        
    }

    System.out.println("The values are: ");
    
    for(int i =0; i<4; i++)
    {
        System.out.println(marks[i]); //Output
    }
    scan.close();
}
}