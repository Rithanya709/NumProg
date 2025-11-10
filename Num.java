import java.util.Scanner;

public class Num {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        System.out.println("ENTER TWO NUMBERS");
        int a = in.nextInt();
        int b = in.nextInt();
        String comp = a>b? "A IS GREATER" : "B IS GREATER";
        System.out.println(comp);
     }
}