class Collage{
    String Collage ="NGP Collage";
    void display(){
        System.out.println(Collage);
    }
}
class student extends Collage{

}
class teacher extends Collage{

}
public class withinheritance{
    public static void main(String[] args){
        student s= new student();
        teacher t= new teacher();
        s.display();
        t.display();
    }
}