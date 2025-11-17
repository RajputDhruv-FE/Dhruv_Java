import java.util.Scanner;
public class StringBufferDemo{
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        Scanner sc = new Scanner(System.in);

        String str;
        str = sc.nextLine();

        String[] arr = str.split(",");

        for (String arr1 : arr) {
            sb.append(arr1 + "\n");
        }
       System.out.println(sb);

    }
}