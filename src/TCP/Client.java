package TCP;
import java.net.*;
import java.io.*;
public class Client {
    public static void main(String[] args) throws Exception{
        Socket soc = new Socket("localhost", 6000);
        InputStream in = soc.getInputStream(); //byte oriented
        OutputStream out = soc.getOutputStream(); //byte oriented

        //You can attach these io objects to other streams
        BufferedReader br = new BufferedReader(new InputStreamReader(soc.getInputStream())); //character oriented

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(out)); //character oriented
        bw.write("Message for the server");

        int c;
        while((c = br.read()) != -1){
            System.out.print((char)c);
        }
        soc.close();
    }
}