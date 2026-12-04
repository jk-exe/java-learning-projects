import java.util.Scanner;
import java.util.ArrayList;
public class Names {
    String []names;
    String []reverse;
    ArrayList<String>nameAry = new ArrayList<String>(); 
    int totalNames=10;
    String inputName="";
    Scanner scr = new Scanner(System.in);
    
    public void storeNames(){
        
        System.out.println("Enter total no to enter");
        this.totalNames=this.scr.nextInt();
        this.scr.nextLine();
        this.names=new String[this.totalNames];
        this.reverse=new String[this.totalNames];
        for(int i=0;i<this.totalNames;i++){
            System.out.println("Enter Name :");
            inputName=this.scr.nextLine();
            this.names[i]=inputName;
            nameAry.add(inputName);
        }
        System.out.println("Students Names");
        System.out.println(nameAry);
        System.out.println("===============");
        for(int j=0;j<this.totalNames;j++){
            
            String nm = this.names[j];
            String str="";
            for(int l=nm.length()-1;l>=0;l--){
                str+=nm.charAt(l);
            }
            this.reverse[j]=str;
           System.out.println(nameAry.get(j));
            // System.out.print(this.names[j].toUpperCase()+"<=>");
            System.out.print(this.reverse[j]);
            System.out.println();
            int wordLength = this.names[j].length();
            for(int k=0;k<wordLength*2+2;k++)
            {
                System.out.print("_");
            }
             System.out.println("");
        }
    }
    public static void main(String args[]){
        Names name = new Names();
        // String n = "jaikishan";
        // System.out.println(n.length());
        // for(int m=n.length()-1;m>=0;m--){
        //     System.out.print(n.charAt(m));
        // }
        name.storeNames();
    }
}
