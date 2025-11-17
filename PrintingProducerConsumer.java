


public class PrintingProducerConsumer{
    int[] print_queue = new int[10];
    int count = 0;
   

    public synchronized  void ProduceDocument(int data){
        
       while(count == 10){
           try {
               wait();
           } catch (Exception e) {

           }
       }

       
           print_queue[count] = data;
           count++;
           System.out.println("Produced Document: "+data);
           
       
     
         notify();
        
    }
    public synchronized  void PrintDocument(){

        while(count == 0){
            try {
                wait();
            } catch (Exception e) {

            }
        }
            System.out.println("Printed Document: "+print_queue[10-count]);
            count--;
        
        notify();  
    }
    public static void main(String[] args) {
        PrintingProducerConsumer pc = new PrintingProducerConsumer();
        Producer p1 = new Producer(pc);
        Consumer c1 = new Consumer(pc);
        p1.start();
        c1.start();
    }



}
 class Producer extends Thread{
    PrintingProducerConsumer pc;
    public Producer(PrintingProducerConsumer pc){
        this.pc = pc;
    }
    
     public void run(){
        
            for(int i=0;i<20;i++){
                pc.ProduceDocument(i);
            }
        
        
    }
}
 class Consumer extends Thread{

    PrintingProducerConsumer pc;
    public Consumer(PrintingProducerConsumer pc){
        this.pc = pc;
    }
    
     public void run(){
      
            for(int i=0;i<20;i++){
                pc.PrintDocument();
            }
      
        
    }
}