import java.util.Scanner;

public class ArmstrongChecker {
    public static void main(String[] args) {
        // 1. Setup: Get input from the user
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number to check: ");
        int n = input.nextInt();
        
        int sum = 0;
        int temp = n;
        
        int digits = String.valueOf(n).length();

   
        while (temp > 0) {
         
            int d = temp % 10;
            
           
            sum += Math.pow(d, digits);
             
            temp /= 10;
        }

         
        if (sum == n) {
            System.out.println(n + " is an Armstrong number.");
        } else {
            System.out.println(n + " is NOT an Armstrong number.");
        }
        
        input.close();
    }
}
