public class Main1{
    public static void main(String[] args) {
        printer pr =new printer();
        Thread t1 = new Thread(pr);
        Thread t2 = new Thread(pr);
        Thread t3 = new Thread(pr);
        t1.setName("Java Developer");
        t2.setName("Python developer");
        t3.setName("c developer");

        t1.start();
        t2.start();
        t3.start();
    }
}