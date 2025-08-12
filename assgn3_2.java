interface Login {
    boolean login(String u, String p);
}

abstract class Person implements Login {
    String name, id;
    Person(String name, String id) { this.name = name; this.id = id; }
    abstract String getRole();
}

class Student extends Person {
    Student(String name, String id) { super(name, id); }
    public boolean login(String u, String p) { return u.equals("student") && p.equals("1234"); }
    String getRole() { return "Student"; }
}

public class assgn3_2 {
    public static void main(String[] args) {
        Person p = new Student("Akash", "S42");
        if (p.login("student", "1234")) {
            System.out.println("Student Login Successful");
            System.out.println("Role: " + p.getRole());
            System.out.println("Name: " + p.name);
            System.out.println("ID: " + p.id);
        }
    }
}
