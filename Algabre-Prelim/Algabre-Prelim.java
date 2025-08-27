import java.util.Scanner;

public class AlgabrePrelim {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter price of items: ");
        double price = sc.nextDouble();
      
         System.out.print("Enter quantity: ");   
         int qty = sc.nextInt();
         double total = price * qty;
         
         System.out.printf("Total amount: %.2f%n",total);
         
                        
    }
    
}
