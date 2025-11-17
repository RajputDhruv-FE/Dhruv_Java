package student.details;

public class Student{
    private String name;
    private  int rollno;
    private String course;

    public Student(String name,int rollno,String course){
       this.name = name;
       this.rollno = rollno;
       this.course = course;    
    }

    public void displayDetails(){
        System.out.println("Name:"+this.name);
        System.out.println("Roll No:"+this.rollno);
        System.out.println("Course:"+this.course);
    }
    public  String getCourse(){
        return this.course;
    } 

}
