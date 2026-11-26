
import java.util.Scanner;

class printnum extends Thread{ 
    @Override
    public void run(){
        
        System.out.println("Printing num activity started");
        for(int i = 1 ;i<5;i++){
            System.out.println(i);
        }
        thread.sleep(3000);
        System.out.println("Printing Activity completed");
    }
}