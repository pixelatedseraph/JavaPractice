package OOP;
import java.io.*;
public class Hello {
    public static void main(String[] args) throws IOException{
        System.out.println("hello");
        int num;
        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(in);
        num = Integer.parseInt(br.readLine());
        System.out.println(num);
    }
}