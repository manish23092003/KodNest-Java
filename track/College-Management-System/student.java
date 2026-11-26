public class student extends Person{
    String course;
    double fee;
    public student(int id,String name,int age,String course,double fee){
        super(id,name,age);
        this.course = course;
        this.fee = fee;
    }

    @Override
    public double calculatePayment(){
        return fee;
    }
     @Override
    public void paymentdetails(){
        System.out.print(course);
        System.out.print(fee);
    }
    @Override
    public void displayRole(){
        System.out.println("Student");
    }
}