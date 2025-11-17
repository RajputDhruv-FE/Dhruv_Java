import java.net.*;
public  class TestURL{
    public static void main(String[] args) throws Exception {
            URL url = new URL("https://www.google.com:80/index.html");
            System.out.println(url.getProtocol());
            System.out.println(url.getHost());
            System.out.println(url.getPort());
            System.out.println(url.getFile());
            System.out.println(url.getQuery());
    }
}