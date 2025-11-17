package student.operations;
import student.details.Student;



public class StudentOperation extends Student{
    public StudentOperation(String name,int rollno,String course){
        super(name,rollno,course);
    }
    public void CheckEligibility(Student s){
        
        if(s.getCourse().equals("IT")){
            System.err.println("Eligible");
        }
        else{
            System.out.println("not eligible");
        }
    }
    
}