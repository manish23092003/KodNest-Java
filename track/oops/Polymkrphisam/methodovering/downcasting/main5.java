class main5{
    public static void main(String[] args) {
        child1 ch1 = new child1();
        accessMethod(ch1);
        child2 ch2 = new child2();
        accessMethod(ch2);

    }
    public static void accessMethod(parent ref) {
        ref.disp1();
        ref.disp2();
        if(ref instanceof child1){
            ((child1)(ref)).disp3();
        }else{
            ((child2)(ref)).disp3();
        }
        
    }
}