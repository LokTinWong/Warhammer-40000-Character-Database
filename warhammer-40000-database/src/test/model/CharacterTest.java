package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CharacterTest {
    
    private Character c1;
    private Character c2;
    private Character c3;

    @BeforeEach
    void runBefore() {
        c1 = new Character("Titus", "Imperium of Man", "Astartes", "Ultramarines", "Alive");
        c2 = new Character("Cultist", "Chaos", "", "", "Dependent");
        c3 = new Character("Loken", "Imperium of Man", "Astartes", "", "");

        c1.addQuote("Try to keep up.");
        c2.addQuote("Death to the false Emperor!");
    }

    @Test
    void testConstructor() {
        assertEquals("Titus", c1.getName());
        assertEquals("Imperium of Man", c1.getFaction());
        assertEquals("Astartes", c1.getSubFaction());
        assertEquals("Ultramarines", c1.getChapter());
        assertEquals("Alive", c1.getStatus());
    }

    @Test
    void testConstructorSomeEmptyFields() {
        assertEquals("Cultist", c2.getName());
        assertEquals("Chaos", c2.getFaction());
        assertEquals("", c2.getSubFaction());
        assertEquals("", c2.getChapter());
        assertEquals("Dependent", c2.getStatus());
    }

    @Test
    void testSetName() {
        assertEquals("Titus", c1.getName());
        c1.setName("Calgar");
        assertEquals("Calgar", c1.getName());
    }

    @Test
    void testSetNameTwice() {
        assertEquals("Titus", c1.getName());
        c1.setName("Calgar");
        assertEquals("Calgar", c1.getName());
        c1.setName("Demetrian Titus");
        assertEquals("Demetrian Titus", c1.getName());
    }

    @Test
    void testSetFaction() {
        assertEquals("Imperium of Man", c1.getFaction());
        c1.setFaction("Humanity");
        assertEquals("Humanity", c1.getFaction());
    }

    @Test
    void testSetFactionTwice() {
        assertEquals("Imperium of Man", c1.getFaction());
        c1.setFaction("Humanity");
        assertEquals("Humanity", c1.getFaction());
        c1.setFaction("Mankind");
        assertEquals("Mankind", c1.getFaction());
    }

    @Test
    void testSetSubfaction() {
        assertEquals("Astartes", c1.getSubFaction());
        c1.setSubfaction("Adeptus Astartes");
        assertEquals("Adeptus Astartes", c1.getSubFaction());
    }

    @Test
    void testSetSubfactionTwice() {
        assertEquals("Astartes", c1.getSubFaction());
        c1.setSubfaction("Adeptus Astartes");
        assertEquals("Adeptus Astartes", c1.getSubFaction());
        c1.setSubfaction("Space Marines");
        assertEquals("Space Marines", c1.getSubFaction());
    }

    @Test
    void testSetSubfactionFromEmpty() {
        assertEquals("", c2.getSubFaction());
        c2.setSubfaction("Holy Sons of Lorgar");
        assertEquals("Holy Sons of Lorgar", c2.getSubFaction());
    }

    @Test
    void testSetSubfactionToEmpty() {
        assertEquals("Astartes", c1.getSubFaction());
        c1.setSubfaction("");
        assertEquals("", c1.getSubFaction());
    }

    @Test
    void testSetChapter() {
        assertEquals("Ultramarines", c1.getChapter());
        c1.setChapter("Crimson Fists");
        assertEquals("Crimson Fists", c1.getChapter());
    }

    @Test
    void testSetChapterFromEmpty() {
        assertEquals("", c3.getChapter());
        c3.setChapter("Luna Wolves");
        assertEquals("Luna Wolves", c3.getChapter());
    }

    @Test
    void testSetChapterToEmpty() {
        assertEquals("Ultramarines", c1.getChapter());
        c1.setChapter("");
        assertEquals("", c1.getChapter());
    }

    @Test
    void testSetStatus() {
        assertEquals("Alive", c1.getStatus());
        c1.setStatus("Missing");
        assertEquals("Missing", c1.getStatus());
    }

    @Test
    void testSetStatusFromEmpty() {
        assertEquals("", c3.getStatus());
        c3.setStatus("Alive");
        assertEquals("Alive", c3.getStatus());
    }

    @Test
    void testSetStatusToEmpty() {
        assertEquals("Alive", c1.getStatus());
        c1.setStatus("");
        assertEquals("", c1.getStatus());
    }

    @Test
    void testAddQuote() {
        assertEquals("Try to keep up.", c1.getQuote(0));
        c1.addQuote("For the Emperor!");
        assertEquals("For the Emperor!", c1.getQuote(1));
    }

    @Test
    void testAddQuoteTwice() {
        assertEquals("Try to keep up.", c1.getQuote(0));
        c1.addQuote("For the Emperor!");
        assertEquals("For the Emperor!", c1.getQuote(1));
        c1.addQuote("You will die when and where he chooses, not over some personal vendetta!");
        assertEquals("You will die when and where he chooses, not over some personal vendetta!", c1.getQuote(2));
    }

    @Test
    void testAddQuoteFromEmpty() {
        assertEquals(0, c3.getQuotes().size());
        c3.addQuote("I was there, the day Horus slew the Emperor.");
        assertEquals("I was there, the day Horus slew the Emperor.", c3.getQuote(0));
    }

    @Test
    void testRemoveQuote() {
        assertEquals("Try to keep up.", c1.getQuote(0));
        c1.addQuote("For the Emperor!");
        assertEquals("For the Emperor!", c1.getQuote(1));
        assertEquals(2, c1.getQuotes().size());
        c1.removeQuote(0);
        assertEquals("For the Emperor!", c1.getQuote(0));
        assertEquals(1, c1.getQuotes().size());
    }

    @Test
    void testRemoveQuoteToEmpty() {
        assertEquals(1, c2.getQuotes().size());
        c2.removeQuote(0);
        assertEquals(0, c2.getQuotes().size());
    }

    @Test
    void testRemoveQuoteTwice() {
        assertEquals(0, c3.getQuotes().size());
        c3.addQuote("I was there, the day Horus slew the Emperor.");
        c3.addQuote("I was never a Son of Horus. I was and remain a Luna Wolf.");
        c3.removeQuote(0);
        c3.removeQuote(0);
        assertEquals(0, c3.getQuotes().size());
    }
}
