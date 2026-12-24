package com.ericbhooks.darkwood.systemmessage;

import javax.swing.*;

/**
 * SystemMessagemanager.java
 * Author: Eric Hooks, 2026
 * Purpose: To display system messages agnostically.
 */
public class SystemMessageManager {
    /**
     * Main constructor for the SystemMessageManager class.
     */
    public SystemMessageManager() {

    }

    /**
     * Static method to output a system message.
     */
    public static void outputSystemMessage(String msg, String title) {
       //Check to see if we are in the console or in a window
       if(System.console() != null) {
           //We are running in the console
            System.out.println(msg);
       }

       else {
           //We are running graphically
           JOptionPane.showMessageDialog(null, msg, title, JOptionPane.INFORMATION_MESSAGE);
       }
    }

    /**
     * Static method to output a system error.
     */
    public static void outputSystemError(String msg, String title) {
        //Check to see if we are in the console or in a window
        if(System.console() != null) {
            //We are running in the console
            System.err.println(msg);
        }

        else {
            //We are running graphically
            JOptionPane.showMessageDialog(null, msg, title + " - Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
