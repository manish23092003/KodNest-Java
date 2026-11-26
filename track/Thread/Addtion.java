
import java.util.Scanner;

class Addtion extends Thread{ 
    @Override
    public void run(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Addtion activity started");
        System.out.println("Enter the a ");
        int a = sc.nextInt();
        System.out.println("Enter the b");
        int b = sc.nextInt();
        int res = a+b;
        System.out.println("Addtion res = "+res);
        System.out.println("Addtion Activity completed");
    }
}