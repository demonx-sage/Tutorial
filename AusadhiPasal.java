import java.util.Scanner;

public class AusadhiPasal{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter the medicine");
        String medX = scan.nextLine();
        String medY = scan.nextLine();
        String medZ = scan.nextLine();
        
        System.out.println("Enter the Quantity");
        int qtyX = scan.nextInt();
        int qtyY = scan.nextInt();
        int qtyZ = scan.nextInt();
        
        System.out.println("Enter the Price");
        double priceX = scan.nextDouble();
        double priceY = scan.nextDouble();
        double priceZ = scan.nextDouble();
        
        scan.nextLine();
        
        System.out.println("Ausadhi Pasal");
        System.out.println(medX + " , " + " Quantity : " + qtyX + " , " + " Price : " + priceX);
        System.out.println(medY + " , " + " Quantity : " + qtyY + " , " + " Price : " + priceY);
        System.out.println(medZ + " , " + " Quantity : " + qtyZ + " , " + " Price : " + priceZ);
        
        }
}