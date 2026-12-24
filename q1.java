class student{
    double total;
    double mark(double  m1,double m2,double m3){
        total=m1+m2+m3;
        return total;
    }
}
class Average extends  student{
    double mark(){
        return (total)/3;
    }
}
public class q1 {
    public static void main(String[] args) {
        Average a = new Average();
        System.out.println("Total :" + a.mark(89.5, 67.9, 97.6));
        System.out.println("Average :"+ a.mark());

    }
    
}
