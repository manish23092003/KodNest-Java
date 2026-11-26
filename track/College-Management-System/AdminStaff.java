class AdminStaff extends  Person{
    String department;
    double salary;
    public AdminStaff(int id, String name,int age , String department,double salary)
    {
        super(id,name,age);
        this.department = department;
        this.salary = salary;

    }
    @Override
    public double calculatePayment(){
        return salary;
    }
     @Override
    public void paymentdetails(){
        System.out.print(""  +salary);
    }
    @Override
    public void displayRole(){
        System.out.println("Admin Staff");
    }
}