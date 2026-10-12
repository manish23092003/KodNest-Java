class StudentApp{
    public static void main(String[] args) {
        Student s1 = new Student(11,"Arjun");
        Student s2= new Student(11,"Raju");
        Student s3= new Student(11,"Arjun");
        Student s4 = new Student(22,"Ravi");
        s1.display();
        s2.display();
        s3.display();
        System.out.println(s1.getClass());
        System.out.println(s4.getClass());
    }
}