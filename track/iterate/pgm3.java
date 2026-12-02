
import java.util.ArrayList;
import java.util.Collections;

class pgm3{
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(30);
        al.add(20);
        al.add(50);
        al.add(40);
        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);
        System.out.println(Collections.max(al));
        System.out.println(Collections.min(al));
        ArrayList al1 = new ArrayList();
        al1.add("Zonni");
        al1.add("Anu");
        al1.add("Banu");
        al1.add("Raja");
        al1.add("Yuva");
        Collections.sort(al1);
        System.out.println(al1);

        
    }
}