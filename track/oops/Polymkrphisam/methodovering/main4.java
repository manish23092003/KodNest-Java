public class main4{
    public static void main(String[] args) {
        javadev jd =new javadev();
        accessMethod(jd);
        pythondev pd = new pythondev();
        accessMethod(pd);
    }
    public static void accessMethod(developer dev) {
        dev.work();
        dev.project();
        
    }
}