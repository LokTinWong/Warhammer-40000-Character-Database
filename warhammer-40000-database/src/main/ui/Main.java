package ui;

import java.io.FileNotFoundException;

/*
 * Creates a new DatabasePlayer object to run the application.
 */
public class Main {
    public static void main(String[] args) {
        try {
            new DatabasePlayer();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run CharacterDatabase: file not found");
        } catch (InterruptedException e) {
            // Nothing needs to be done here.
        }
    }
}