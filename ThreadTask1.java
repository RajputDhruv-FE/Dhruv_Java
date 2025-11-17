public class ThreadTask1{
    synchronized static void displayTable(int n){
        for(int i = 1;i<=10;i++){
            
            System.out.println(n*i);
        }
    }
    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();
        t1.start();
        t2.start();

       
    }
}
class Thread1 extends Thread{
    public void run(){
       ThreadTask1.displayTable(2);
    }   
}
class Thread2 extends Thread{
    public void run(){
         ThreadTask1.displayTable(5);
        
    }  
}