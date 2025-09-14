package persistence;

import model.Character;
import model.CharacterDatabase;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {
    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // Test passed.
        }
    }

    @Test
    void testWriterEmptyCharacterDatabase() {
        try {
            CharacterDatabase cd = new CharacterDatabase();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyCharacterDatabase.json");
            writer.open();
            writer.write(cd);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyCharacterDatabase.json");
            cd = reader.read();
            assertEquals(0, cd.getCharacters().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown.");
        }
    }

    @Test
    void testWriterGeneralCharacterDatabase() {
        try {
            CharacterDatabase cd = new CharacterDatabase();
            cd.addCharacter(new Character("LokTin", "ImperiumOfMan", "AdeptusMechanicus", "None", "Alive"));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralCharacterDatabase.json");
            writer.open();
            writer.write(cd);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralCharacterDatabase.json");
            cd = reader.read();
            ArrayList<Character> characters = cd.getCharacters();
            assertEquals(1, characters.size());
            checkCharacter("LokTin", characters.get(0));

        } catch (IOException e) {
            fail("Exception should not have been thrown.");
        }
    }
}