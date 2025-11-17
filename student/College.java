package student;
import student.details.Student;
import student.operations.StudentOperation;


public class College{
    public static void main(String[] args) {
        Student s1 = new Student("Dhruv",101,"IT");
        StudentOperation so = new StudentOperation("Meet",102,"CS");
        so.CheckEligibility(s1);
    }
}

