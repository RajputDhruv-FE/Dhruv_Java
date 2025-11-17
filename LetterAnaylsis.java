

class Volvel extends Thread
{
    LetterAnaylsis la;
    public Volvel(LetterAnaylsis la){
        this.la = la;
    }
    public void run(){
       
        la.extractVovels();
    }
}
class Consonant extends Thread
{
    LetterAnaylsis la;
    public Consonant(LetterAnaylsis la){
        this.la = la;
    }
    public void run(){
         try {
        Thread.sleep(1000);
            
        } catch (Exception e) {
        }
        la.extractConsonants();
    }
}

public class LetterAnaylsis{
    String data;

    public LetterAnaylsis(String s ){
        this.data = s;
    }
    
    public void extractVovels(){
        for(int i = 0 ; i<data.length();i++){
            
            char ch = data.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
               ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U' ){
                   System.out.print(ch+" ");
               }
        }
        System.err.println("");

    }
    public void extractConsonants(){
        for(int i = 0 ; i<data.length();i++){
            char ch = data.charAt(i);
            if( (ch>='a' && ch<='z') || (ch>='A' && ch<='Z') ){
                if(!(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
                   ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U' )){
                       System.out.print(ch+" ");
                   }
            }
        }
        System.err.println("");


    }
    public static void main(String[] args) {
        LetterAnaylsis la = new LetterAnaylsis("Hello");
        Volvel v = new Volvel(la);
        Consonant c = new Consonant(la);
        v.start();
        c.start();

try {
    
        v.join();
        c.join();
} catch (Exception e) {
}
        
    }
}