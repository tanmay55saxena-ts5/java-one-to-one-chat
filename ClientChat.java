import java.io.*;
import java.net.*;
public class ClientChat{
    public static void main(String[] args){
        try{
            Socket s = new Socket("localhost",8000);
            System.out.println("connected to server...");
            PrintWriter out = new PrintWriter(s.getOutputStream(),true);
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            String msg;
            for(;;){
                System.out.print("client:");
                msg = console.readLine();
                out.println(msg);
                if(msg.equals("bye"))break;
                msg = in.readLine();
                
                if(msg.equals("bye"))break;
                System.out.println("Server:"+msg);
            }
            s.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}