import java.util.Scanner;
public class Calculator{
    int a = 0;
    int b = 0;
    int choice = 0;
    int result = 0;
    Scanner scr = new Scanner(System.in);
    public int sum(int a,int b){
        int res = 0;
        res = a+b;
        System.out.println("Sum of "+a+" and "+b+" is "+res);
        return 0; 
    }
    public int sub(int a,int b){
           int res = 0;
        res = a-b;
        System.out.println("SUB of "+a+" and "+b+"="+res);
        return 0; 
    }
    public int mul(int a,int b){
           int res = 0;
        res = a*b;
        System.out.println("Multiply of "+a+" and "+b+" is "+res);
        return 0; 
    }
    public int divide(int a,int b){
           int res = 0;
        res = a/b;
        System.out.println("Divide of "+a+" and "+b+"="+res);
        return 0; 
    }
    public void getInput(){
        
        System.out.println("\nEnter two numbers");
        this.a = Integer.parseInt(this.scr.nextLine());
       this.b = Integer.parseInt(this.scr.nextLine());
    }
    public void getChoice(){
        System.out.print("SUM(1),SUB(2)");
       System.out.println("");
       System.out.println("MULTIPLY(3),DIVIDE(4)");
        System.out.println("\nEnter Your Choice");
        this.choice = Integer.parseInt(this.scr.nextLine());
        this.calculate();
    }
    public int calculate(){
        switch(this.choice){
        case 1:
            this.result = this.sum(this.a,this.b);
            break;
        case 2:
            this.result = this.sub(this.a,this.b);
            break;
        case 3:
           this.result = this.mul(this.a,this.b);
           break;
        case 4:
           this.result = this.divide(this.a,this.b);
           break;
        case 0:
        System.out.println("Existing Calculator");
        break; 
        default:
         System.out.println("Invalid choice. Please try again.");
         break;
     //   continue; // Ask for input again if the choice is invalid
        }
       // System.out.println(null);
        return this.result;
    }
    public static void main(String args[])
    {
      Calculator calc = new Calculator();
     
      calc.getInput();
       calc.getChoice();
     }
       

       
    
}