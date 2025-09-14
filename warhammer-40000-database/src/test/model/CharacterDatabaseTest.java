package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CharacterDatabaseTest {
    private CharacterDatabase database;
    private Character c1;
    private Character c2;
    private Character c3;

    @BeforeEach
    void runBefore() {
        database = new CharacterDatabase();
        c1 = new Character("Titus", "Imperium of Man", "Astartes", "Ultramarines", "Alive");
        c2 = new Character("Cultist", "Chaos", "", "", "Dependent");
        c3 = new Character("Loken", "Imperium of Man", "Astartes", "", "");
    }

    @Test
    void testConstructor() {
        assertTrue(database.getCharacters().isEmpty());
    }

    @Test
    void testAddCharacter() {
        assertTrue(database.getCharacters().isEmpty());
        database.addCharacter(c1);

        ArrayList<Character> oneCharacterList = new ArrayList<Character>();
        oneCharacterList.add(c1);

        assertEquals(oneCharacterList, database.getCharacters());
    }

    @Test
    void testRemoveCharacterOnly() {
        assertTrue(database.getCharacters().isEmpty());
        database.addCharacter(c1);
        database.removeCharacter(0);
        assertTrue(database.getCharacters().isEmpty());
    }

    @Test
    void testRemoveCharacterMiddle() {
        assertTrue(database.getCharacters().isEmpty());
        database.addCharacter(c1);
        database.addCharacter(c2);
        database.addCharacter(c3);

        ArrayList<Character> oneCharacterList = new ArrayList<Character>();
        oneCharacterList.add(c1);
        oneCharacterList.add(c3);

        database.removeCharacter(1);
        assertEquals(oneCharacterList, database.getCharacters());
    }

    @Test
    void testRemoveCharacterTwice() {
        assertTrue(database.getCharacters().isEmpty());
        database.addCharacter(c1);
        database.addCharacter(c2);
        database.addCharacter(c3);

        ArrayList<Character> oneCharacterList = new ArrayList<Character>();
        oneCharacterList.add(c1);

        database.removeCharacter(1);
        database.removeCharacter(1);
        assertEquals(oneCharacterList, database.getCharacters());
    }

    @Test
    void testFindCharacter() {
        assertTrue(database.getCharacters().isEmpty());
        database.addCharacter(c1);
        database.addCharacter(c2);
        database.addCharacter(c3);

        assertEquals(1, database.findCharacter("Cultist"));
    }

    @Test
    void testFindCharacterFail() {
        assertTrue(database.getCharacters().isEmpty());
        database.addCharacter(c2);
        database.addCharacter(c3);

        assertEquals(-1, database.findCharacter("Titus"));
    }

    @Test
    void testFilterCharacter() {
        assertTrue(database.getCharacters().isEmpty());
        database.addCharacter(c1);
        database.addCharacter(c2);
        database.addCharacter(c3);

        ArrayList<Character> imperiumCharacters = new ArrayList<Character>();
        imperiumCharacters.add(c1);
        imperiumCharacters.add(c3);
        assertEquals(imperiumCharacters, database.filterCharacter("Imperium of Man"));
    }

    @Test
    void testFilterCharacterFail() {
        assertTrue(database.getCharacters().isEmpty());
        database.addCharacter(c1);
        database.addCharacter(c2);
        database.addCharacter(c3);

        ArrayList<Character> emptyList = new ArrayList<Character>();

        assertEquals(emptyList, database.filterCharacter("Aeldari"));
    }
}
