class Student{
    String name;
}
public class passbyvalue2 {
    static void changeName(Student s){
        s.name="than";
        
    }
    public static void main(String[] args) {
        Student s1 =new Student();
        s1.name="vaish";
        System.out.println("Before:"+s1.name);
        changeName(s1);
        System.out.println("After:"+s1.name);
    }
}
