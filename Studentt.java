public class Studentt {
    String name;
    int age;
    String department;

    Studentt(){
        name = "Unknown";
        age = 0;
        department= "Not Assigned";
    }

    Studentt(String n){
        name  = n;
        age = 20;
        department = "CS";
    }

    Studentt(String n , int a){
        name = n;
        age = a;
        department = "AI & DS";
    }

    Studentt(String n, int a, String d){
        name = n;
        age = a;
        department = d;
    }

    void display(){
        System.out.println("Student name  " + name);
        System.out.println("Student age : " + age);
        System.out.println("Student department : " + department);
        System.out.println("--------------------------------------");
    }

    public static void main(String[] args) {
        Studentt s1 = new Studentt();
        Studentt s2 = new Studentt("Anu");
        Studentt s3 = new Studentt("Bala", 20);
        Studentt s4 = new Studentt("Cathy", 20, "CSE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
