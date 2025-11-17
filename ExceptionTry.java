class CustomLimitException extends RuntimeException{

    public CustomLimitException(String msg) {
        super(msg);
    }
    
}
class Student{
    int count_course = 0;
    public void registercourse(String course){
        if(count_course < 5){
            count_course++;
            System.out.println("reg");
        }
        else{
            throw new CustomLimitException("limit exceded");
        }
    }
}
public class ExceptionTry{
    public static void main(String[] args) {
        Student s1 = new Student();
        try {
             s1.registercourse("Ai");
        s1.registercourse("Ai");
        s1.registercourse("Ai");
        s1.registercourse("Ai");
        s1.registercourse("Ai");
        s1.registercourse("Ai");
        } catch (CustomLimitException e) {
            System.out.println(e);
        }
       
    }
}