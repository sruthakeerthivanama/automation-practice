public class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Ram", 22);
        Student s2 = new Student("Sita", 21);

        s1.display();
        s2.display();
    }
}