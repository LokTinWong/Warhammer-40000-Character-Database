package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

import model.Character;
import model.CharacterDatabase;

/*
 * Represents a reader that reads CharacterDatabase from JSON data stored in file.
 * This class takes reference from JsonReader.java in JsonSerializationDemo.
 */
public class JsonReader {
    private String source;
    
    /*
     * EFFECTS: constructs a reader to read the given source file.
     */
    public JsonReader(String source) {
        this.source = source;
    }

    /*
     * EFFECTS: reads CharacterDatabase from the source file and returns it
     *          throws IOException if there is an error while reading file
     */
    public CharacterDatabase read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseWorkRoom(jsonObject);
    }

    /*
     * EFFECTS: reads given source file as a string and returns it as a string
     *          throws IOException if there is an error while reading file
     */
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    /*
     * EFFECTS: analyses CharacterDatabase from given jsonObject and returns it
     */
    private CharacterDatabase parseWorkRoom(JSONObject jsonObject) {
        CharacterDatabase cd = new CharacterDatabase();
        addCharacters(cd, jsonObject);
        return cd;
    }

    /*
     * MODIFIES: cd
     * EFFECTS: analyses characters from jsonObject and adds them to the CharacterDatabase cd
     */
    private void addCharacters(CharacterDatabase cd, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("characters");
        for (Object json : jsonArray) {
            JSONObject nextCharacter = (JSONObject) json;
            addCharacter(cd, nextCharacter);
        }
    }

    /*
     * MODIFIES: cd
     * EFFECTS: analyses character from jsonObject and adds it to CharacterDatabase
     */
    private void addCharacter(CharacterDatabase cd, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String faction = jsonObject.getString("faction");
        String subFaction = jsonObject.getString("subfaction");
        String chapter = jsonObject.getString("chapter");
        String status = jsonObject.getString("status");
        JSONArray quotes = jsonObject.getJSONArray("quotes");
        Character character = new Character(name, faction, subFaction, chapter, status);
        
        for (Object quote : quotes) {
            character.addQuote(quote.toString());
        }
        
        cd.addCharacter(character);
    }
}
