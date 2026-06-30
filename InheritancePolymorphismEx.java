class Employee {
    protected String name;
    protected int empid;

    public void setdetails(String name, int empid) {
        this.name = name;
        this.empid = empid;
    }

    public void work() {
        System.out.println("Employee is working.");
    }
}

class SoftwareEngineer extends Employee {
    private String programmingLanguage;

    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void work() {
        System.out.println("Software Engineer is coding in " + programmingLanguage);
    }
}

public class InheritancePolymorphismEx {
    public static void main(String[] args) {
        SoftwareEngineer se = new SoftwareEngineer();
        se.setdetails("Shivani", 101);
        System.out.println("Employee Name: " + se.name);
        System.out.println("Employee ID: " + se.empid);
        se.setProgrammingLanguage("Java");
        se.work();
    }
}
