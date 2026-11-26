
import java.util.Scanner;

class pgm {
    public static void main(String[] args) {
        System.out.println("Connection established");
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a: ");
            int a = sc.nextInt();
            System.out.println("enter the b: ");
            int b = sc.nextInt();
            int res = a/b;
            System.out.println("Result: "+res);
            
        } catch (ArithmeticException e) {
            System.out.println("cannot divide by zero");
        }
        System.out.println("Connection terminated");
    }
}