import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import javax.crypto.spec.DESKeySpec;


public class FileHandling {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        try{
            System.out.println("enter name");
            String name = sc.nextLine();
             FileWriter w = new FileWriter("data.txt");
            }
        catch{}
        
        
         try{
            BufferedReader r = new BufferedReader(new FileReader("data.txt"));
            String line;
            while((line = r.readLine())!=null){
                System.out.println(line);
            }
            r.close();

         }
          catch(IOException O) {
          System.out.println("cant read a file"+o.get);
          }
}}
