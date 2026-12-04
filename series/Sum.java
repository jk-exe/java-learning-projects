import java.util.Scanner;

public class Sum {
    Scanner scr = new Scanner(System.in);
    int size = 0;
    int totalSum = 0;
    int totalEven=0;
    int totalOdd=0;
    public void getInput(){
        System.out.println("Enter no to get sum:");
        this.size = this.scr.nextInt();
        System.out.println("Total sum from 1 to "+this.size+" is "+this.sumOfSeries(this.size));
        System.out.println("Total Even No is "+this.totalEven+" Total Odd Number is "+this.totalOdd); 
    }
    public int sumOfSeries(int n){
        this.totalSum = this.size*(this.size+1)/2;
        for(int s=1;s<=this.size;s++){
            if(s%2==0){
                this.totalEven++;
            }else{
                this.totalOdd++;
            }
        }
        return this.totalSum;
    }
    public static void main(String args[]){
        Sum s = new Sum();
        s.getInput();
    }
}
