class employee {
    // Attributes
    String name, email;
    int id, age;
    double salary;

    // methods
    void setDetails(String name, String email, int id, int age, double salary) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.age = age;
        this.salary = salary;
        System.out.println("Employee Record Added");
    }

    void getDetails() {
        System.out.println("Employee Id" + "\t" + this.id);
        System.out.println("Employee Name" + "\t" + this.name);
        System.out.println("Employee Email" + "\t" + this.email);
        System.out.println("Employee Salary" + "\t" + this.salary);
        System.out.println("Employee Age" + "\t" + this.age);

    }

}

public class employee {
public static void main(String[] args) {
    employee manager = new employee();
    manager.setDetails("Amit Kumar",
     "amit@gmail.com", 1, 28, 67543);
     manager.getDetails();
}
}