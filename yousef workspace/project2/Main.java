package project2;
import java.util.Scanner ;  
public class Main {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
int n = in .nextInt();
while (n-->0) {
String x = in .next();
if(x.length() > 10) {
System.out.println(x.charAt(0) + Integer.toString(x.length() - 2) + x.charAt(x.length() - 1));

} 
else {System.out.println(x);}





}


    in .close();
    }
}