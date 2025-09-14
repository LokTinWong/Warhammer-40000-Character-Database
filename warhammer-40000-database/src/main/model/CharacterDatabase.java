package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

/*
 * Represents a database storing profiles of Warhammer 40,000 characters.
 */
public class CharacterDatabase implements Writable {
    private ArrayList<Character> characters;

    public CharacterDatabase() {
        characters = new ArrayList<Character>();
    }

    /*
     * REQUIRES: new character must have a unique name within characters
     * MODIFIES: this
     */
    public void addCharacter(Character character) {
        characters.add(character);
        EventLog.getInstance().logEvent(new Event("Added " + character.getName() + " to database."));
    }

    /*
     * REQUIRES: characters.size() > 0 and 0 <= index <= (characters.size() - 1) 
     * MODIFIES: this
     * EFFECTS: removes character of given index from characters
     */
    public void removeCharacter(int index) {
        EventLog.getInstance().logEvent(new Event("Removed " + characters.get(index).getName() + " from database."));
        characters.remove(index);
    }

    /*
     * REQUIRES: characters.size() > 0 and name.length() > 0
     * EFFECTS: searches for character with given name in characters, return index of said character
     * or -1 if not found
     */
    public int findCharacter(String name) {
        int index = 0;
        
        for (Character c : characters) {
            if (c.getName().equals(name)) {
                EventLog.getInstance().logEvent(new Event("Successfully found " + name + "."));
                return index;
            } else {
                index++;
            }
        }

        EventLog.getInstance().logEvent(new Event("Failed to find \"" + name + "\" in database."));
        return -1;
    }

    /*
     * REQUIRES: characters.size() > 0 and name.length() > 0
     * EFFECTS: return ArrayList of characters in characters belonging to factionName, return
     * empty ArrayList if none found
     */
    public ArrayList<Character> filterCharacter(String factionName) {
        ArrayList<Character> filteredCharacters = new ArrayList<Character>();

        for (Character c : characters) {
            if (c.getFaction().equals(factionName)) {
                filteredCharacters.add(c);
            }
        }

        return filteredCharacters;
    }

    public ArrayList<Character> getCharacters() {
        return characters;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("characters", charactersToJson());
        return json;
    }

    /*
     * EFFECTS: returns characters in this CharacterDatabase as a JSON array
     */
    private JSONArray charactersToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Character c : characters) {
            jsonArray.put(c.toJson());
        }

        return jsonArray;
    }
}
