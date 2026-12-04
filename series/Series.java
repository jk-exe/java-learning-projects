import java.util.Scanner;
public class Series{
    int n;
    int lastV=0;
    int pillars=0;
    Scanner scr = new Scanner(System.in);
    public Series(int a){
        this.n=a;
       this.getNumberOfRows();
    }
    public void getNumberOfRows(){
        System.out.println("Enter no of rows");
         this.n = this.scr.nextInt();
         this.pillars=this.n/3*2;  
    }
    public void printSeries(){
        //right angle traing//
        
        System.out.println("");
        for(int i=this.n/2;i>1;i--){
            for(int w=1;w<this.n-1;w++){
            System.out.print(" ");
        }
            for(int j=1;j<=i-1;j++){
                 System.out.print(" * ");
            }
            System.out.println("");
        }
        
        //System.out.println("==================");
        //simple traingle//
        for(int k=1;k<=this.n;k++)
        {
            for(int l=0;l<this.n-k;l++)
            {
                System.out.print(" ");
            }
            for(int m=1;m<=(k*2-1);m++){
                System.out.print("*");
                this.lastV=m;
            }
            System.out.println("");
        }
        //print pillars//
        for(int o=0;o<=this.pillars;o++){
            System.out.print("*");
            for(int k=1;k<this.lastV;k++){
                if(k==this.lastV-1){
                    System.out.print("*");
                }else{
                System.out.print(" ");}
            }
             System.out.println(" ");
        }
        for(int p=1;p<=this.lastV;p++){
            System.out.print("*");
        }
    }
}