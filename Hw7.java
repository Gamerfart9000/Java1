package test;

class Student {
    int id;
    String name;
    String course;

    void display() {
        System.out.println("ID     : " + id);
        System.out.println("Name   : " + name);
        System.out.println("Course : " + course);
    }
}

public class Hw7 {
    public static void main(String[] args) {
        Student s = new Student();

        s.id = 101;
        s.name = "Rahul Sharma";
        s.course = "Computer Science";

        s.display();
    }
}
