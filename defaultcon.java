public class defaultcon {
    String name;
    int age;

    void display() {
        System.out.println("Student name : " + name);
        System.out.println("Student age : " + age);
    }
    public static void main(String[] args) {
        defaultcon s1 = new defaultcon();
        s1.display();
    }
}


