
import java.io.FileReader;
import java.io.FileWriter;

public class fileRW{
    public static void main(String[] args) {
        String path1 = "D:\\input.txt.txt";   
        String path2 = "D:\\output.txt.txt";
        FileReader fr = null;
        FileWriter fw = null;

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            int data;
            while(((data = fr.read()) != -1)){
                fw.write(data);
            }
            System.out.println("Successfully File Reader and Writer");
            
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        finally{
            try {
                if(fr != null) fr.close();
                if(fw != null) fw.close();
                
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}