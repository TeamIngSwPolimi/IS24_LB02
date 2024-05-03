package it.polimi.ingsw;

import it.polimi.ingsw.client.Client;
import org.jetbrains.annotations.NotNull;
import it.polimi.ingsw.server.Server;

import java.util.Scanner;

public class Launcher {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Mode: ");
        String mode = scanner.next().toLowerCase(); // Convert input to lowercase to avoid case sensitivity
        scanner.close();

        if (isPartialMatch(mode, "server")) {
            Server.launch();
        } else if (isPartialMatch(mode, "gui")) {
            Client.launch("GUI", args);
        } else if (isPartialMatch(mode, "cli")) {
            Client.launch("CLI", args);
        } else {
            System.out.println("Invalid input. Please enter a valid mode.");
        }
    }

    // Method to check for partial matches between the input string and the available option
    private static boolean isPartialMatch(@NotNull String input, @NotNull String option) {
        return input.toLowerCase().contains(option.toLowerCase()) || option.toLowerCase().contains(input.toLowerCase());
    }
}
