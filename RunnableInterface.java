public class RunnableInterface implements Runnable {

    public void run(){
        try {
            for (int i = 0; i < 10; i++) {
            System.out.println("thread :"+i);
            Thread.sleep(500);
        }
        } catch (Exception e) {
        }
        
    }
    public static void main(String[] args) {
        RunnableInterface obj1 = new RunnableInterface();
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj1);
        try {
             t1.start();
        t1.join();
        t2.start();
        t1.join();
        } catch (Exception e) {
        }
        System.out.println("main");
       

        
    }
}