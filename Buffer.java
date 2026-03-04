import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class Buffer {
    public static void  main(String[] args){
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try{
        int a = Integer.parseInt(br.readLine());
        int b = Integer.parseInt(br.readLine());
        int c = a+b;
        System.out.println(c);
    }
    catch(IOException e){
        System.err.println("Error reading Input.");
        System.err.println(e.getMessage());
    }
    catch(NumberFormatException e){
        System.err.println("Invalid integer");
        System.err.println(e.getMessage());
    }
 }
}