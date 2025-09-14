package model;

import java.util.ArrayList;

import org.json.JSONObject;
import persistence.Writable;

/*
 * Represents a Warhammer 40,000 character with a name, faction, subfaction, chapter, status,
 * and a list of the character's quotes.
 * Each character must have a non-empty name and faction.
 * 
 * Only characters with the subfaction "Adeptus Astartes" have the option to insert a chapter.
 * This restriction will be implemented in the ui package.
 */ 
public class Character implements Writable {
    private String name;
    private String faction;
    private String subfaction;
    private String chapter;
    private String status;
    private ArrayList<String> quotes;

    /*
     * REQUIRES: name.length() > 0 and faction.length() > 0
     */
    public Character(String name, String faction, String subfaction, String chapter, String status) {
        this.name = name;
        this.faction = faction;
        this.subfaction = subfaction;
        this.chapter = chapter;
        this.status = status;
        quotes = new ArrayList<String>();
    }

    /* 
     * REQUIRES: name.length() > 0
     * MODIFIES: this
     */
    public void setName(String name) {
        this.name = name;
    }

    /* 
     * REQUIRES: faction.length() > 0
     * MODIFIES: this
     */
    public void setFaction(String faction) {
        this.faction = faction;
    }

    /* 
     * MODIFIES: this
     */
    public void setSubfaction(String subfaction) {
        this.subfaction = subfaction;
    }

    /* 
     * MODIFIES: this
     */
    public void setChapter(String chapter) {
        this.chapter = chapter;
    }

    /* 
     * MODIFIES: this
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /*
     * REQUIRES: quote.length() > 0
     * MODIFIES: this
     * EFFECTS: add quote to existing list of quotes of character
     */
    public void addQuote(String quote) {
        quotes.add(quote);
        EventLog.getInstance().logEvent(new Event("Added quote for " + getName() + "."));
    }

    /*
     * REQUIRES: quotes.size() > 0 and 0 <= index <= (quotes.size() - 1)
     * MODIFIES: this
     * EFFECTS: remove quote of given index in existing list of quotes
     */
    public void removeQuote(int index) {
        quotes.remove(index);
        EventLog.getInstance().logEvent(new Event("Removed quote from " + getName() + "."));
    }

    public String getName() {
        return name;
    }

    public String getFaction() {
        return faction;
    }

    public String getSubFaction() {
        return subfaction;
    }

    public String getChapter() {
        return chapter;
    }

    public String getStatus() {
        return status;
    }

    /*
     * REQUIRES: quotes.size() > 0 and 0 <= index <= (quotes.size() - 1)
     * EFFECTS: return quote of given index in existing list of quotes
     */
    public String getQuote(int index) {
        return quotes.get(index);
    }

    /*
     * REQUIRES: quotes.size() > 0
     */
    public ArrayList<String> getQuotes() {
        return quotes;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("faction", faction);
        json.put("subfaction", subfaction);
        json.put("chapter", chapter);
        json.put("status", status);
        json.put("quotes", quotes);
        return json;
    }
}
