class Student {

    private int rollno;
    private String name;

    public void setRollNo(int rollno) {
        this.rollno = rollno;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollno;
    }

    public String getName() {
        return name;
    }
}

public class EncapsulationEx {
    public static void main(String[] args) {
        Student s = new Student();
        s.setRollNo(101);
        s.setName("Shivani");
        System.out.println("Student Roll No: " + s.getRollNo());
        System.out.println("Student Name: " + s.getName());
    }
}
