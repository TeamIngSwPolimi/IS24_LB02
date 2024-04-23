import client.Client;
import server.Server;

public class Launcher {
    public static void main(String[] args) {
        if(args[0].equalsIgnoreCase("server")){
            Server.launch();
        }else if(args[0].equalsIgnoreCase("GUI")){
            Client.launch("GUI", args); //start client on GUI mode
        } else if(args[0].equalsIgnoreCase("CLI")) {
            //start client on CLI mode
        }
    }
}
