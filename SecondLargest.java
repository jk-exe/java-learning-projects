import java.util.Scanner;
public class SecondLargest {
    Scanner scr = new Scanner(System.in);
    int []ary = new int[10];
    public void input(){
        System.out.println("Enter 10 numbers");
        for(int i=0;i<10;i++){
            this.ary[i] = this.scr.nextInt();
        }
        System.out.println(this.ary);
    }
    public static void main(String args[]){
        SecondLargest s = new SecondLargest();
        s.input();
    }
}
