import java.util.*;
public class que{
    public static void main(String[] args){
        int quee[] = new int[5];
        int front =0;
        int rear = 0;
        quee[rear++]=10;
        quee[rear++]=20;
        quee[rear++]=30;
        System.out.println("Size: " + (rear-front));
        front++;
        System.out.println("size: "+(rear-front));
        
    }
}