public class Professor extends  Person{
    String subject;
    double salary;
    public Professor(int id,String name,int age,String subject,double salary){
        super(id, name, age);
        this.subject = subject;
        this.salary = salary;
    }
    @Override
    public double calculatePayment(){
        return salary;
    }
    @Override
    public void paymentdetails(){
        System.out.print(salary);
    }
    @Override
    public void displayRole(){
        System.out.println("  Professor");
    }
}