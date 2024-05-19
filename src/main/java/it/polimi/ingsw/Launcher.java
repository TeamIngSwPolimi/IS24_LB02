package it.polimi.ingsw;

import it.polimi.ingsw.client.ClientGUI;
import it.polimi.ingsw.client.ClientCLI;
import it.polimi.ingsw.server.Server;
import org.jetbrains.annotations.NotNull;

public class Launcher {
    public static void main(String[] args) {
        String mode = "gui"; // Default mode is GUI

        try {
            if (args != null && args.length > 0) {
                mode = args[0].toLowerCase(); // If args is provided, use the first argument as mode
            }

            if (isPartialMatch(mode, "gui") || mode.isEmpty()) {
                ClientGUI.launch(args);
            } else if (isPartialMatch(mode, "server")) {
                Server.launch();
            } else if (isPartialMatch(mode, "cli")) {
                ClientCLI.launch(args);
            } else {
                System.out.println("Invalid input. Please enter a valid mode.");
            }
        } catch (Exception e) {
            Server.launch(); // Launch the server in case of error
        }
    }

    // Method to check for partial matches between the input string and the available option
    private static boolean isPartialMatch(@NotNull String input, @NotNull String option) {
        return input.toLowerCase().contains(option.toLowerCase()) || option.toLowerCase().contains(input.toLowerCase());
    }
}
