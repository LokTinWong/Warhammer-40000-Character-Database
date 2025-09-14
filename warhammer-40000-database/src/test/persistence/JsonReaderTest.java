package persistence;

import model.Character;
import model.CharacterDatabase;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            reader.read();
            fail("IOException expected.");
        } catch (IOException e) {
            // Test passes
        }
    }

    @Test
    void testReaderEmptyWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCharacterDatabase.json");
        try {
            CharacterDatabase cd = reader.read();
            assertEquals(0, cd.getCharacters().size());
        } catch (IOException e) {
            fail("Couldn't read from file.");
        }
    }

    @Test
    void testReaderGeneralWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralCharacterDatabase.json");

        try {
            CharacterDatabase cd = reader.read();
            ArrayList<Character> characters = cd.getCharacters();
            assertEquals(2, characters.size());
            checkCharacter("Titus", characters.get(0));
            checkCharacter("Loken", characters.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file.");
        }
    }
}
