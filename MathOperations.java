import java.util.Scanner;

public class MathOperations{
    public static void main(String[] args){
        int a = 10;
        int b = 5;
    // arithmetic
        System.out.println(a-b);
        
        
        
        
    // unary
         System.out.println(a++);
         System.out.println(++b);
         
         
        
         
    // assignment
         System.out.println(a = b);
         
         
         
         
    // relational
        if(a > b){
            
        System.out.println(a + " is greater  than b");
    }
    
    
    
    // logical
    
         System.out.println(a > b);
         
         
         
         
    // ternary
    int age = 17;
    
    String result = (age >= 18)  ?  "Adult" : "Child";
    
    }
}