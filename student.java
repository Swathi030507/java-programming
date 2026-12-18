public class student {
    String name;
    int age;

    student() {
        name = "vinoth kumar";
        age = 20;
    }

    void display() {
        System.out.println("Student name:" + name);
        System.out.println("Student age:" + age);
    }

    public static void main(String[] args) {
        student s1 = new student();
        s1.display();
    }
}
