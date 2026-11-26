class CollegeManagement{
    public static void main(String[] args) {
        student s1 = new student(101,"Rahul",20,"Java",25000);
        student s2 = new student(102,"Priya",21,"Python",30000);
        Professor p1 = new Professor(201,"Mahesh",40,"Java",60000);
        Professor p2 = new Professor(202,"Kavya",36,"SQL",65000);
        AdminStaff a1 = new AdminStaff(301,"Ramesh",32,"Accounts",35000);
        Person[] people = {s1,s2,p1,p2,a1};
        double totalPayment = 0.0;
        for(Person p : people){
            p.showDetails();
            p.displayRole();
            p.paymentdetails();
            totalPayment +=p.calculatePayment();
        }
        System.out.println("Expected total payment: "+totalPayment);
    }
}