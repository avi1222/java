import java.util.*;
/* Functions - Block of code which is used to perform a specific task. It is a collection of statements that are grouped together to perform an operation. Functions are used to avoid repetition of code and to make the code more readable and maintainable.
can be called n times. only executes when called.
reduces redundancy and increases reusability of code.
may or may not take input parameters and may or may not return a value.
return_type func_name (inputs or formal arguments/parameters)
{
    //body of function
    return value;
}
*/

public class functions { 
    // Input + Output Function
    int findSum(int a, int b){
        return a+b;
    }

    // No Input + Output Function
    int findProd(){
        int x = 10;
        int y = 20;
        return x*y;
    }

    // Input + No Output Function
    void findDiff(int a, int b){
         int ret;
         if(a>b){
             ret = a-b;
         }
         else{
             ret = b-a;
         }
         //Ternary Operator 
         //ret = (a>b)? a-b:b-a;
         System.out.println(ret);
    }
    
    // No Input + No Output Function
    void findQuo(){
        int x = 10;
        int y = 20;
        System.out.println(x/y);
    }
    public static void main (String[] args){
        functions obj = new functions();
        int a = 10;
        int b = 20;
        int result = obj.findSum(a, b);
        System.out.println(result);
        int prod = obj.findProd();
        System.out.println(prod);
        int c = 30;
        int d = 40;
        obj.findDiff(c,d);
        obj.findQuo();
    }
}
