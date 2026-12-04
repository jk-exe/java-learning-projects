import java.util.Scanner;
import java.io.*;  
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Binary {
    Scanner scr = new Scanner(System.in);
    int s = 0;
    int decimal = 0;
    String binary = "";
    int cof = 0;
    int rem=0;
    String path="output/binary.txt";
    Path pathObj = Path.of(this.path);
    LocalTime time = LocalTime.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss a");
     String formattedTime = time.format(formatter);
    public void getNumber(){
        System.out.println("Enter Decimal to Convert in Binary:");
        this.decimal = this.scr.nextInt();
        System.out.println("Binary of "+this.decimal+" is "+this.getBinary(this.decimal));
    }
    public String getBinary(int d){
        while(d>=1){
            cof = d%2;
            d = d/2;
            this.binary=this.binary+cof;
        }
        String content ="Binary of "+this.decimal+" is "+this.binary+" time:-"+formattedTime; 
        try { 
            if(Files.exists(pathObj)) {
                 Files.write(pathObj, (content + System.lineSeparator()).getBytes(), StandardOpenOption.APPEND);
            }else{
                Writer w = new FileWriter(this.path);  
                w.write(content);  
                w.close(); 
            }
            
            
        } catch (IOException e) {  
            e.printStackTrace();  
        }  
        return this.binary;
    }
    public static void main(String args[]){
        Binary bn = new Binary();
        bn.getNumber();
    }
}
