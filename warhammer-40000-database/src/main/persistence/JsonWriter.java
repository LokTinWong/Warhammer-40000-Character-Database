package persistence;

import model.CharacterDatabase;

import org.json.JSONObject;

import java.io.*;

/*
 * Represents a writer that writes the JSON representation of CharacterDatabase to a file.
 * This class takes reference from JsonWriter.java in JsonSerializationDemo.
 */
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    /*
     * EFFECTS: constructs the writer to write to given destination file
     */
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    /*
     * MODIFIES: this
     * EFFECTS: opens writer, but throws FileNotFoundException if destination file cannot
     * be opened for writing
     */
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    /*
     * MODIFIES: this
     * EFFECTS: writes JSON representation of CharacterDatabase to file
     */
    public void write(CharacterDatabase cd) {
        JSONObject json = cd.toJson();
        saveToFile(json.toString(TAB));
    }

    /*
     * MODIFIES: this
     * EFFECTS: closes writer
     */
    public void close() {
        writer.close();
    }

    /*
     * MODIFIES: this
     * EFFECTS: writes given string to file
     */
    private void saveToFile(String json) {
        writer.print(json);
    }
}
