import java.util.Scanner;

public class RickshawFare{
    public static void main(String[] args){
        double pricekm = 40.5;
        double pricemin = 4.4;
        Scanner scan = new Scanner(System.in);
        System.out.println("Distance in km");
        double km = scan.nextDouble();
        System.out.println("Time in minutes");
        double time = scan.nextDouble();
        scan.nextLine();
        System.out.println("Is the  passenger local?");
        String passenger = scan.nextLine();
        System.out.println("Is it night time?");
        String str = scan.nextLine();

        double fare = km * pricekm + time * pricemin;

        if(passenger.equals("Yes")){
            fare = fare * 0.5;
        }
        if(str.equals("Yes")){
            fare = fare * 1;
        }

        System.out.println("Total price in Rs: " + fare);
    }
}