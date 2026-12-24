package com.ericbhooks.darkwood.gameterminal;

import com.ericbhooks.darkwood.systemmessage.SystemMessageManager;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

/**
 * GameTerminal.java
 * Author: Eric Hooks, 2026
 * Purpose: To serve as the main terminal for the game.
 */

public class GameTerminal {
    //Variable for the main terminal object
    private Terminal term;

    /**
     * Constructor for the GameTermainl class.
     */
    public GameTerminal() {
        try {
            //Create a new terminal
            term = new DefaultTerminalFactory().setTerminalEmulatorTitle("Darkwood").createTerminal();
            SystemMessageManager.outputSystemMessage("Terminal Created Successfully.");
        }

        catch(IOException ioe) {
            SystemMessageManager.outputSystemError("Unable to create Game Terminal.");
            System.exit(-1);
        }
    }
}
