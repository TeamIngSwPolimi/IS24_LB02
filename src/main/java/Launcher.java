import client.Client;
import client.view.CLIApplication;
import server.Server;

import java.util.Scanner;

public class Launcher {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Mode: ");
        String mode = scanner.next();
        scanner.close();
        if (mode.equalsIgnoreCase("server")) {
            Server.launch();
        } else if (mode.equalsIgnoreCase("GUI")) {
            Client.launch("GUI", args); //start client on GUI mode
        } else if (mode.equalsIgnoreCase("cli")) {
            //start client on CLI mode
            CLIApplication.launch();
        }
    }
}
