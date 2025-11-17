public class ThreadTimeTable {
    String [] slots = new String[6];
   public synchronized  void TimeSlot(int slot,String sub){
    if(slot< 0 || slot> slots.length){
        System.err.println("Invalid Slot");
        return;
    }
    if(slots[slot] != null){
        System.err.println("Slot already filled for "+slots[slot]);
        return;
    }
    slots[slot] = sub;
    System.out.println("Lecture of "+sub+" is set on slot "+slot);
   }
   public void display(){
    for(int i =0;i<slots.length;i++){
        System.out.println("Slot "+i+" : "+slots[i]);
    }
   }
   public static void main(String[] args) {
       ThreadTimeTable tt = new ThreadTimeTable();
       OOJP t1 = new OOJP(tt);
       PTS t2 = new PTS(tt);
         MATHS t3 = new MATHS(tt);

         t1.start();
         t2.start();
         t3.start();

         try {
            t1.join();
            t2.join();
            t3.join();
         } catch (Exception e) {
            
         }
            tt.display();

   }
}
class OOJP extends Thread{
    ThreadTimeTable tt;
    public OOJP(ThreadTimeTable tt){
        this.tt = tt;
    }
    public void run(){
        tt.TimeSlot(1, "OOJP");
        tt.TimeSlot(4, "OOJP");
    }
}
class PTS extends Thread{
    ThreadTimeTable tt;
    public PTS(ThreadTimeTable tt){
        this.tt = tt;
    }
    public void run(){
        tt.TimeSlot(2, "PTS");
        tt.TimeSlot(5, "PTS");
    }
}
class MATHS extends Thread{
    ThreadTimeTable tt;
    public MATHS(ThreadTimeTable tt){
        this.tt = tt;
    }
    public void run(){
        tt.TimeSlot(5, "MATHS");
        tt.TimeSlot(0, "MATHS");
    }
}