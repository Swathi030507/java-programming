public class Studentpara{
    String name;
    int age;
    Studentpara(String n, int a){
        name = n;
        age = a;
    }
    void display(){
        System.out.println("Student name : " + name);
        System.out.println("Student age : " + age);
    }
    public static void main(String[] args) {
        Studentpara s1 = new Studentpara("Anu", 20);
        Studentpara s2 = new Studentpara("Bala", 20);
        s1.display();
        s2.display();
    }
}