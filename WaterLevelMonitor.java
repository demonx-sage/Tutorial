import java.util.Scanner;

public class WaterLevelMonitor{
    public static void main(String[] args){
        Scanner water = new Scanner(System.in);
        
        
        System.out.println("Enter water level");
        double level = water.nextDouble();
        
        String isCareful = (level >= 1000)? "Careful" : "Safe";
        System.out.println(isCareful);
        
    }
}