import java.io.*;
import java.net.*;

public class ServerChat {
    public static void main(String[] args){
        try {                           
            ServerSocket ss = new ServerSocket(8000);
            System.out.println("server connected,waiting for client....");
            Socket s = ss.accept();
            System.out.println("client connected.");
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
            String msg;
            for(;;){
                msg = in.readLine();
                if (msg.equals("bye")) break;
                System.out.println("client: "+ msg);
                System.out.print("server: ");
                msg = console.readLine();
                out.println(msg);
                if(msg.equals("bye")) break;
            }
            s.close();
            ss.close();
        } catch(Exception e) {          
            e.printStackTrace();
        }
    }                                   
}
