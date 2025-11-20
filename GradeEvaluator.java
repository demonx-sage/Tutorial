import java.util.Scanner;

public class GradeEvaluator{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter the marks");
        int grade = scan.nextInt();
        
        String total = (grade >= 40) ? "Pass" : "Fail";
        System.out.println("\tFailed");
    }
}