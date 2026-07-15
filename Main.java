class Student {
    private String name;
    private String designation;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Parth Vaidya");
        s.setDesignation("Software Engineer");
        System.out.println(s.getName());
        System.out.println(s.getDesignation());
    }
}