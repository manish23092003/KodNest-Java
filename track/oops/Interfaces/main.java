class main{
    public static void main(String[] args) {
        Square s = new Square();
        s.input();
        s.output();
        Shape ref;
        ref=s;
        ref.input();
        ref.output();
    }
}