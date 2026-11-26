public class main{
    public static void main(String[] args) {
        child1 ch1 =new child1();
        child2 ch2 = new child2();
        accessMethod(ch1);
        accessMethod(ch2);

    }
    static void accessMethod(Parent ref){
        ref.disp1();
        ref.disp2();
    }
}