package it.polimi.ingsw;

import it.polimi.ingsw.client.ClientCLI;
import it.polimi.ingsw.client.ClientGUI;
import it.polimi.ingsw.server.Server;
import org.jetbrains.annotations.NotNull;

public class Launcher {
    public static void main(String[] args) {
        String mode = "gui"; // Default mode is GUI
        String ipAddress = "127.0.0.1"; // Default IP address
        try {
            if (args != null && args.length > 0) {
                String firstArg = args[0].toLowerCase();

                if (isPartialMatch(firstArg, "server") || isPartialMatch(firstArg, "gui") || isPartialMatch(firstArg, "cli")) {
                    mode = firstArg; // Use the first argument as mode
                    if (args.length > 1) {
                        ipAddress = args[1]; // Use the second argument as IP address if provided
                    }
                } else
                    ipAddress = args[0];// Use the first argument as IP address if provided
            }
            if (isPartialMatch(mode, "gui") || mode.isEmpty())
                ClientGUI.launch(args, ipAddress);
            else if (isPartialMatch(mode, "server"))
                Server.launch();
            else if (isPartialMatch(mode, "cli"))
                ClientCLI.launch(args, ipAddress);
            else
                System.out.println("Invalid input. Please enter a valid mode.");
        } catch (Exception e) {
            Server.launch(); // Launch the server in case of error
        }
    }

    private static boolean isPartialMatch(@NotNull String input, @NotNull String option) {    // Method to check for partial matches between the input string and the available option
        return input.toLowerCase().contains(option.toLowerCase()) || option.toLowerCase().contains(input.toLowerCase());
    }
}