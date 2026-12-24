package com.ericbhooks.darkwood.systemmessage;

/**
 * SystemMessagemanager.java
 * Author: Eric Hooks, 2026
 * Purpose: To display system messages agnostically.
 */

import javax.swing.*;

public class SystemMessageManager {
    /**
     * Main constructor for the SystemMessageManager class.
     */
    public SystemMessageManager() {

    }

    /**
     * Static method to output a system message.
     */
    public static void outputSystemMessage(String msg) {
       //Check to see if we are in the console or in a window
       if(System.console() != null) {
           //We are running in the console
            System.out.println(msg);
       }

       else {
           //We are running graphically
           JOptionPane.showMessageDialog(null, msg, "Darkwood", JOptionPane.INFORMATION_MESSAGE);
       }
    }

    /**
     * Static method to output a system error.
     */
    public static void outputSystemError(String msg) {
        //Check to see if we are in the console or in a window
        if(System.console() != null) {
            //We are running in the console
            System.err.println(msg);
        }

        else {
            //We are running graphically
            JOptionPane.showMessageDialog(null, msg, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
