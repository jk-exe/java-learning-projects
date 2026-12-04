// This is a simple Java program
import java.util.Scanner;
 public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int s = 0;
        // Print "Hello, World!" to the console
        System.out.println("Enter number to make table");
        String input = scanner.nextLine();
         int number = Integer.parseInt(input);
        System.out.println("you have entered "+input);
        
        for(int j=0;j<=15;j++){
             System.out.print("=");
        } System.out.println();
        for(int i=1;i<=13;i++){ 
            s=i*number;
            System.out.println(number+" * "+i+" = "+s);
        }
        scanner.close();
    }
}
