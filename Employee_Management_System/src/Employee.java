public class Employee implements emp {
    private int ID;
    private String Name;
    private String Title;
    private double salary;

    public Employee(int ID,String Name,String Title,double salary){
        this.ID = ID;
        this.Name = Name;
        this.Title = Title;
        this.salary = salary;
    }

    public void setID(int ID){this.ID = ID;}
    public int getID(){return ID;}

    public void setName(String Name){this.Name = Name;}
    public String getName(){return Name;}

    public void setTitle(String Title){this.Title = Title;}
    public String getTitle(){return Title;}

    public void setsalary(double salary){this.salary = salary;}
    public double getsalary(){return salary;}


    public void RaiseSalary(double percentage){
        salary = salary + (salary * (percentage/100));
    }

    public void PrintEmployeeDetails(){
       
        System.out.println("EmployeeID: " + ID);

        System.out.println("Employee Name: " + Name);
        
        System.out.println("Job Title: " + Title);
        
        System.out.println("Salary: " + salary);
    }
}
