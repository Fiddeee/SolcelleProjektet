package org.example.solcelleprojekt.application;

import javafx.application.Application;

/**
 * The entry point of the solar panel program.
 * Starts the JavaFX application.
 */
public class Launcher {

    /**
     * Launches the solar panel program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        Application.launch(SolarApplication.class, args);
    }
}