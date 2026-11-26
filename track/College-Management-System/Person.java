public abstract class Person{
    int id;
    String name;
    int age;

    Person(int id,String name,int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public void showDetails(){
        System.out.print(id);
        System.out.print(name);
        System.out.print(age);
    }
    abstract double calculatePayment();
    abstract void displayRole();
    abstract void paymentdetails();
    
}