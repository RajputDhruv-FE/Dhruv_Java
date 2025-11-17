
import java.util.StringTokenizer;

public class EcommFeedBackForm {

    static String AnalyzeFeddback(String msg) {
        String[] data = msg.split(":");
        String name = data[0];
        StringTokenizer st = new StringTokenizer(msg, " ");
        while (st.hasMoreTokens()) {
            if (st.nextToken().equalsIgnoreCase("excelent")) {

                return name + " has used the keyword excelent in their feedback\n";
            }
        }
        return "";
    }

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        String msg = AnalyzeFeddback("Dhruv: the product is fucked up");
        sb.append(msg);
        msg = AnalyzeFeddback("Daksh: the product is excelent");
        sb.append(msg);
        msg = AnalyzeFeddback("Meet: the product is excelent");
        sb.append(msg);
        msg = AnalyzeFeddback("Henil: the product is excelent");
        sb.append(msg);
        System.out.println(sb);
    }
}
