class Test{
    int count =0;
    synchronized  void display(){
        for(int i = 1;i<=100000;i++){
            count++;
            // System.out.println(i);
        }
    }
}
class ThreadA extends Thread{
    Test t;
    public ThreadA(Test t){
        this.t = t;
    }
    public void run(){
        t.display();
    }   
}
class ThreadB extends Thread{
    Test t;
    public ThreadB(Test t){
        this.t = t;
    }
    public void run(){
        t.display();
    }  
}

public class Synch{
    public static void main(String[] args) {
        Test t1 = new Test();
        ThreadA tA = new ThreadA(t1);
        ThreadB tB = new ThreadB(t1);
        tA.start();
        tB.start();

        try{
            tA.join();
            tB.join();
        }
        catch(Exception e){

        }
        System.out.println(t1.count);
        
    }
}