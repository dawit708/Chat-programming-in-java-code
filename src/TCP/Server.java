package TCP;

import java.net.*;
import java.io.*;
public class Server {
    public static void main(String[] args) throws Exception{
        ServerSocket ss = new ServerSocket(6000);
        System.out.println("SERVER waits for the clients request.");
        Socket soc = ss.accept(); // Listens client request


        BufferedReader br = new BufferedReader( //Read text efficiently; Read complete lines
                new InputStreamReader( //Convert bytes to characters
                        soc.getInputStream() //Get the socket input stream. This reads raw bytes from the network.
                )
        );
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(soc.getOutputStream()));
        System.out.println(soc.getPort());
        bw.write("This is a message from the server");
        bw.flush();

        int a;
        while((a=br.read()) != -1){
            System.out.print((char)a);
        }
        soc.close();
    }
}
