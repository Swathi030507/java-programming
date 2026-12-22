public class studentthiskey {
    String name;
    int age;
    studentthiskey(String name, int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println("--------------------------");
        System.out.println("Student name : " + name);
        System.out.println("Student age : " + age);
        System.out.println("--------------------------");
    }
    public static void main(String[] args) {
        studentthiskey s1 = new studentthiskey("Anu", 20);
        s1.display();
    }
}

