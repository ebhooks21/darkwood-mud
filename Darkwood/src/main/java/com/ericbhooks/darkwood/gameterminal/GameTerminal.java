package com.ericbhooks.darkwood.gameterminal;

import com.ericbhooks.darkwood.systemmessage.SystemMessageManager;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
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

    //Variable for the terminal name
    private String tName;

    //Variable for the game screen
    private Screen gScreen;

    //Variable to track the terminal size
    private TerminalSize tSize;

    /**
     * Constructor for the GameTermainl class.
     */
    public GameTerminal(String terminalName) {
        tName = terminalName;

        try {
            //Create a new terminal
            term = new DefaultTerminalFactory()
                    .setTerminalEmulatorTitle(tName)
                    .createTerminal();

            //Create the game screen
            gScreen = new TerminalScreen(term);

            while(true) {
                tSize = gScreen.doResizeIfNecessary();

                if(tSize != null) {
                    SystemMessageManager.outputSystemMessage("Screen Resize", tName);
                }
            }
        }

        catch(IOException ioe) {
            SystemMessageManager.outputSystemError("Unable to create Game Terminal.", tName);
            System.exit(-1);
        }
    }
}
