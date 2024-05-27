package it.polimi.ingsw;

import it.polimi.ingsw.client.ClientCLI;
import it.polimi.ingsw.client.ClientGUI;
import it.polimi.ingsw.server.Server;
import org.jetbrains.annotations.NotNull;
import java.util.regex.Pattern;


public class Launcher {
    private static final Pattern IP_PATTERN = Pattern.compile(
            "^((25[0-5]|2[0-4][0-9]|[0-1]?[0-9][0-9]?)\\.){3}" +
                    "(25[0-5]|2[0-4][0-9]|[0-1]?[0-9][0-9]?)$"
    );

    public static boolean isValidIP(String ip) {
        return ip != null && IP_PATTERN.matcher(ip.trim()).matches();
    }
    public static void main(String[] args) {
        String mode = "gui"; // Default mode is GUI
        String ipAddress = "127.0.0.1"; // Default IP address
        try {
            if (args != null && args.length > 0) {
                String firstArg = args[0].trim();

                if (isPartialMatch(firstArg, "server") || isPartialMatch(firstArg, "gui") || isPartialMatch(firstArg, "cli")) {
                    mode = firstArg; // Use the first argument as mode
                    if (args.length > 1 && isValidIP(args[1])) {
                        ipAddress = args[1]; // Use the second argument as IP address if provided
                    }
                } else
                    if(isValidIP(args[0]))
                        ipAddress = args[0];// Use the first argument as IP address if provided
                    else
                        System.out.println("IP given doesn't exist, localhost will be used instead");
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