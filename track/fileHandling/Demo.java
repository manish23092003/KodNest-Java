import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class Demo {
    public static void main(String[] args) {
        String path1 = "D:\\input.txt";   
        String path2 = "D:\\output.txt";

        try (FileInputStream fis = new FileInputStream(path1);
             FileOutputStream fos = new FileOutputStream(path2)) {

            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }
            System.out.println("Successfully.............");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}