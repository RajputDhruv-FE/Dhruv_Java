public class StudentThreadgroup{
    public static void main(String[] args) {
        ThreadGroup student = new ThreadGroup("college Students");

        Thread s1 = new Thread(student,new Students(),"dhruv");
        Thread s2 = new Thread(student,new Students(),"Meet");
        Thread s3 = new Thread(student,new Students(),"harsh");
        Thread s4 = new Thread(student,new Students(),"Daksh");
        s1.start();
        s2.start();
        s3.start();
        s4.start();
        System.err.println(student.activeCount());

        System.err.println(student.getName());
        try {
            s1.join();
            s2.join();
            s3.join();
            s4.join();
        } catch (Exception e) {
        }
        
    }
}

class Students implements Runnable{
    public void run(){

        SubmitAssignment();
    }
    public void SubmitAssignment(){
        System.err.println(Thread.currentThread().getName()+"'s Assignment Submited");
    }
}