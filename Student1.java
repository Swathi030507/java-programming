class Student1 {
String name;
int age;
Student1 (String n,int a){
    name=n;
    age=a;
}    
void display(){
    System.out.println("Student name:"+name);
    System.out.println("Student Age:"+age);
}
public static void main(String[] args) {
    Student1 s1 = new Student1("ABC",21);
    Student1 s2 = new Student1("XYZ",20);
    s1.display();
    s2.display();
}
}
