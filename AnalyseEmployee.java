public class AnalyseEmployee {
    public static void main(String[] args) {
        String data = "Dhruv,Meet,Mann,Krish,Hitarth";
        String emplist[] = data.split(",");
        System.err.println("No. of Employees are : "+emplist.length);
        String longestname = emplist[0];
        String shortestName = emplist[0];

        for(int i = 0;i<emplist.length;i++){
            if(longestname.length()<emplist[i].length()){
                longestname = emplist[i];
            }
            if(shortestName.length()>emplist[i].length()){
                shortestName= emplist[i];
            }
            System.err.println(emplist[i].toUpperCase());
        }
        System.err.println("Longest name : "+longestname);
        System.err.println("Shortest name : "+shortestName);

        


    }
}