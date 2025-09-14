package ui;

import model.CharacterDatabase;
import model.Event;
import model.EventLog;
import model.Character;
import persistence.*;

import java.io.IOException;
import java.io.FileNotFoundException;

import java.util.Random;
import java.util.ArrayList;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/*
 * A player for CharacterDatabase with a basic user interface.
 * Some methods in this class takes reference from Lab 4 - FlashcardReviewer.
 * Some methods in this class takes reference from WorkRoomApp of JsonSerializationDemo
 * Some methods in this class takes reference from DrawingEditor of SimpleDrawingPlayer
 */
public class DatabasePlayer extends JFrame {

    public static final int WIDTH = 1000;
    public static final int HEIGHT = 600;
    private static final String JSON_STORE = "./data/characterdatabase.json";
    private static final String welcomeImage = "./data/Ultramarines.jpeg";
    private static final String logo = "./data/logo.png";

    private CharacterDatabase characterDatabase;
    private int characterIndex;
    private Random ra;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private JFrame welcomePage;
    private JFrame mainMenuPage;
    private JFrame legendPage;
    private JFrame quitPage;
    private JFrame characterViewPage;
    private JFrame editOptionsPage;
    private JFrame editTextboxPage;
    private JFrame searchPage;
    private JFrame createCharacterPage;

    // EFFECTS: constructs an instance of DatabasePlayer with an interactable user interface
    public DatabasePlayer() throws FileNotFoundException, InterruptedException {
        super("Warhammer 40,000 Character Database");
        initializeFields();
        initializeGraphics();

        welcome();
        Thread.sleep(3000);
        menu();
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates a new CharacterDatabase, sets running to true, instantiates a scanner, random,
     *          JsonWriter, JsonReader, and adds four built-in characters to the database.
     */
    public void initializeFields() throws FileNotFoundException {
        characterDatabase = new CharacterDatabase();
        characterIndex = 0;
        ra = new Random();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        //Four built-in characters, will be shown at the beginning of the event log
        Character c1 = new Character("Titus", "Imperium Of Man", "Adeptus Astartes", "Ultramarines", "Alive");
        Character c2 = new Character("Loken", "Imperium Of Man", "Adeptus Astartes", "Luna Wolves", "");
        Character c3 = new Character("Calgar", "Imperium Of Man", "Adeptus Astartes", "Ultramarines", "Alive");
        Character c4 = new Character("Horus", "Chaos", "Chaos Undivided", "", "Dead");
        c1.addQuote("Try to keep up.");
        c1.addQuote("You will die when and where he chooses, not over some personal vendetta!");
        characterDatabase.addCharacter(c1);
        characterDatabase.addCharacter(c2);
        characterDatabase.addCharacter(c3);
        characterDatabase.addCharacter(c4);
    }

    /*
     * MODIFIES: this
     * EFFECTS: initializes JFrame objects needed for the different pages later in the database
     */
    public void initializeGraphics() {
        welcomePage = new JFrame();
        mainMenuPage = new JFrame();
        quitPage = new JFrame();
        legendPage = new JFrame();
        characterViewPage = new JFrame();
        editOptionsPage = new JFrame();
        editTextboxPage = new JFrame();
        searchPage = new JFrame();
        createCharacterPage = new JFrame();
    }

    /*
     * MODIFIES: this
     * EFFECTS: sets up quitting operations (printing out all saved events to console) for when user closes
     *          the given JFrame
     */
    public void setUpQuittingOperations(JFrame frame) {
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printLog(EventLog.getInstance());
            }
        });
    }

    // EFFECTS: displays a welcome message when the player is first loaded
    public void welcome() {
        frameSetUp(welcomePage);
        Label title = new Label("Welcome to the Warhammer 40,000 Character Database.");
        title.setFont(new Font("Monospaced", Font.BOLD, 25));
        title.setBounds((WIDTH / 2) - 400, (HEIGHT / 2) - 50, 800, 50);
        welcomePage.add(title);
        Label l1 = new Label("\"In the grim darkness of the far future, there is only war.\"");
        l1.setFont(new Font("Monospaced", Font.BOLD, 16));
        l1.setBounds((WIDTH / 2) - 300, (HEIGHT / 2), 600, 50);
        welcomePage.add(l1);
        Label l2 = new Label("The database is pre-loaded with 4 built-in characters.");
        l2.setFont(new Font("Monospaced", Font.BOLD, 14));
        l2.setBounds((WIDTH / 2) - 250, (HEIGHT / 2) + 50, 500, 50);
        welcomePage.add(l2);
        JLabel image = new JLabel();
        Image scaledImg = new ImageIcon(welcomeImage).getImage().getScaledInstance(WIDTH, HEIGHT, Image.SCALE_SMOOTH);
        image.setIcon(new ImageIcon(scaledImg));
        welcomePage.add(image);
        welcomePage.pack();
        welcomePage.setLayout(null);
        welcomePage.setVisible(true);
    }

    // EFFECTS: displays a list of commands in the main menu
    @SuppressWarnings("methodlength")
    public void menu() {
        mainMenuPage.dispose();
        mainMenuPage = new JFrame();
        frameSetUp(mainMenuPage);
        mainMenuPage.add(getWarhammerLogo());
        JButton viewButton = new JButton("View characters");
        viewButton.setBounds((WIDTH / 4), (HEIGHT / 2) - 150, (WIDTH / 2), 50);
        viewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewCharacters(characterDatabase.getCharacters());
            }
        });
        mainMenuPage.add(viewButton);
        JButton createButton = new JButton("Create character");
        createButton.setBounds((WIDTH / 4), (HEIGHT / 2) - 100, (WIDTH / 2), 50);
        createButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addCharacterInit();
            }
        });
        mainMenuPage.add(createButton);
        JButton searchButton = new JButton("Search");
        searchButton.setBounds((WIDTH / 4), (HEIGHT / 2) - 50, (WIDTH / 2), 50);
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchPageInit();
            }
        });
        mainMenuPage.add(searchButton);
        JButton legendButton = new JButton("Legend");
        legendButton.setBounds((WIDTH / 4), (HEIGHT / 2), (WIDTH / 2), 50);
        legendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                legend();
            }
		});
        mainMenuPage.add(legendButton);
        JLabel loadLabel = new JLabel("", SwingConstants.CENTER);
        loadLabel.setBounds((WIDTH / 2) - 200, (HEIGHT / 2) + 150, 400, 50);
        mainMenuPage.add(loadLabel);
        JButton loadButton = new JButton("Load file");
        loadButton.setBounds((WIDTH / 4), (HEIGHT / 2) + 50, (WIDTH / 2), 50);
        loadButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                load(loadLabel);
            }
        });
        mainMenuPage.add(loadButton);
        JButton quitButton = new JButton("Quit");
        quitButton.setBounds((WIDTH / 4), (HEIGHT / 2) + 100, (WIDTH / 2), 50);
        quitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                quit();
            }
		});
        mainMenuPage.add(quitButton);
        displayFrame(mainMenuPage, welcomePage);
    }

    /*
     * MODIFIES: this
     * EFFECTS: Hides hidePage before displaying displayPage.
     */
    public void displayFrame(JFrame displayPage, JFrame hidePage) {
        hidePage.setVisible(false);
        displayPage.setLayout(null);
        displayPage.setVisible(true);
    }

    /*
     * EFFECTS: Creates an image of the Warhammer 40,000 logo, then makes the image a JLabel. Returns this JLabel.
     */
    public JLabel getWarhammerLogo() {
        Image scaledImg = new ImageIcon(logo).getImage().getScaledInstance(300, 70, Image.SCALE_SMOOTH);
        JLabel warhammerLogo = new JLabel(new ImageIcon(scaledImg));
        warhammerLogo.setBounds((WIDTH / 2) - 150, (HEIGHT / 2) - 250, 300, 70);
        return warhammerLogo;
    }

    /*
     * MODIFIES: this
     * EFFECTS: display given list of characters, starting with the first in the list
     */
    public void viewCharacters(ArrayList<Character> characters) {
        if (characters.isEmpty()) {
            System.out.println("No characters in database.\n");
        } else {
            int index = 1;
        
            for (Character c : characters) {
                System.out.println(index + ". " + c.getName());
                index++;
            }
        }

        System.out.println();
        characterIndex = 0;
        viewCharacter(0);
    }

    /*
     * MODIFIES: this
     * EFFECTS: initializes graphics for createCharacterPage and displays components for character-creation
     */
    @SuppressWarnings("methodlength")
    public void addCharacterInit() {
        createCharacterPage.dispose();
        createCharacterPage = new JFrame();
        frameSetUp(createCharacterPage);
        getMainMenuButton(createCharacterPage);
        JLabel nameLabel = new JLabel("Enter name:", SwingConstants.CENTER);
        nameLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        nameLabel.setBounds((WIDTH / 2) - 200, (HEIGHT / 2) - 300, 400, 50);
        createCharacterPage.add(nameLabel);
        JTextField nmTb = createTextField(1, (WIDTH / 2) - 100, (HEIGHT / 2) - 240, 200, 50);
        createCharacterPage.add(nmTb);
        JLabel factionLabel = new JLabel("Enter faction:", SwingConstants.CENTER);
        factionLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        factionLabel.setBounds((WIDTH / 2) - 200, (HEIGHT / 2) - 180, 400, 50);
        createCharacterPage.add(factionLabel);
        JTextField ftb = createTextField(1, (WIDTH / 2) - 100, (HEIGHT / 2) - 120, 200, 50);
        createCharacterPage.add(ftb);
        JLabel subfactionLabel = new JLabel("Enter subfaction:", SwingConstants.CENTER);
        subfactionLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        subfactionLabel.setBounds((WIDTH / 2) - 350, (HEIGHT / 2) - 60, 400, 50);
        createCharacterPage.add(subfactionLabel);
        JTextField sfTb = createTextField(1, (WIDTH / 2) - 250, (HEIGHT / 2), 200, 50);
        createCharacterPage.add(sfTb);
        JLabel chapterLabel = new JLabel("Enter chapter:", SwingConstants.CENTER);
        chapterLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        chapterLabel.setBounds((WIDTH / 2) - 50, (HEIGHT / 2) - 60, 400, 50);
        createCharacterPage.add(chapterLabel);
        JTextField ctb = createTextField(1, (WIDTH / 2) + 50, (HEIGHT / 2), 200, 50);
        createCharacterPage.add(ctb);
        JLabel statusLabel = new JLabel("Enter status:", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        statusLabel.setBounds((WIDTH / 2) - 200, (HEIGHT / 2) + 60, 400, 50);
        createCharacterPage.add(statusLabel);
        JTextField stsTb = createTextField(1, (WIDTH / 2) - 100, (HEIGHT / 2) + 120, 200, 50);
        createCharacterPage.add(stsTb);
        JLabel msgLabel = new JLabel("", SwingConstants.CENTER);
        msgLabel.setFont(new Font("Monospaced", Font.BOLD, 12));
        msgLabel.setBounds((WIDTH / 2) - 400, (HEIGHT / 2) + 230, 800, 40);
        createCharacterPage.add(msgLabel);
        JButton enterButton = new JButton("Enter");
        enterButton.setBounds((WIDTH / 2) - 100, (HEIGHT / 2) + 180, 200, 50);
        enterButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addCharacter(nmTb.getText(), ftb.getText(), sfTb.getText(), ctb.getText(), stsTb.getText(), msgLabel);
            }
		});
        createCharacterPage.add(enterButton);
        displayFrame(createCharacterPage, mainMenuPage);
    }

    /*
     * MODIFIES: this
     * EFFECTS: Creates new character with 5 given fields, and adds character to the database
     */
    public void addCharacter(String nm, String fac, String subfac, String chpt, String sts, JLabel label) {
        if (nm.isEmpty()) {
            label.setText("Name cannot be empty.");
        } else if (isRepeatedName(nm)) {
            label.setText("A character already has that name.");
        } else if (fac.isEmpty()) {
            label.setText("Faction cannot be empty.");
        } else if (!checkChapterEligibility(subfac) && !chpt.isEmpty()) {
            label.setText("Chapter must be empty unless subfaction is \"Adeptus Astartes\".");
        } else {
            Character character = new Character(nm, fac, subfac, chpt, sts);
            characterDatabase.addCharacter(character);
            createCharacterPage.setVisible(false);
            characterIndex = characterDatabase.getCharacters().size() - 1;
            viewCharacter(characterDatabase.getCharacters().size() - 1);
        }
    }

    /*
     * MODIFIES: name
     * EFFECTS: Returns true if given name is already held by a character in the database, false otherwise.
     */
    public boolean isRepeatedName(String name) {
        boolean repeatedName = false;
        
        for (int i = 0; (i < characterDatabase.getCharacters().size()) && !repeatedName; i++) {
            if (name.equalsIgnoreCase(characterDatabase.getCharacters().get(i).getName())) {
                System.out.println("\nCharacter with such name already exists.");
                repeatedName = true;
            } else {
                repeatedName = false;
            }
        }

        return repeatedName;
    }

    /*
     * EFFECTS: Returns true if subFaction is "Adeptus Astartes", false otherwise.
     */
    public boolean checkChapterEligibility(String subFaction) {
        return subFaction.equals("Adeptus Astartes");
    }

    /*
     * MODIFIES: this
     * EFFECTS: remove current character from CharacterDatabase
     */
    public void removeCharacter() {
        characterDatabase.removeCharacter(characterIndex);
        menu();
    }

    /*
     * MODIFIES: this
     * EFFECTS: initializes graphics for searchPage and displays textbox for user to search character by name
     */
    public void searchPageInit() {
        searchPage.dispose();
        searchPage = new JFrame();
        frameSetUp(searchPage);
        getMainMenuButton(searchPage);
        JLabel instructionLabel = new JLabel("Search by name (case sensitive):", SwingConstants.CENTER);
        instructionLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        instructionLabel.setBounds((WIDTH / 2) - 200, (HEIGHT / 2) - 85, 400, 50);
        searchPage.add(instructionLabel);
        JTextField textbox = createTextField(1, (WIDTH / 2) - 150, (HEIGHT / 2) - 25, 300, 50);
        searchPage.add(textbox);
        JLabel responseLabel = new JLabel("", SwingConstants.CENTER);
        responseLabel.setFont(new Font("Monospaced", Font.BOLD, 12));
        responseLabel.setBounds((WIDTH / 2) - 400, (HEIGHT / 2) + 95, 800, 50);
        searchPage.add(responseLabel);
        JButton enterButton = new JButton("Enter");
        enterButton.setBounds((WIDTH / 2) - 100, (HEIGHT / 2) + 35, 200, 50);
        enterButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchCharacter(textbox.getText(), responseLabel);
            }
		});
        searchPage.add(enterButton);
        displayFrame(searchPage, mainMenuPage);
    }

    /*
     * MODIFIES: this
     * EFFECTS: Creates JTextField of given number of columns. Sets bounds of textfield according to given
     *          x, y, width, and height. Returns given textfield.
     */
    public JTextField createTextField(int column, int x, int y, int width, int height) {
        JTextField textbox = new JTextField(column);
        textbox.setBounds(x, y, width, height);
        return textbox;
    }

    /*
     * EFFECTS: search for character of given searchName in CharacterDatabase. If found, display the character.
     *          If not found, indicate so with responseLabel.
     */
    public void searchCharacter(String searchName, JLabel responseLabel) {
        if (characterDatabase.findCharacter(searchName) == -1) {
            responseLabel.setText("No character with such name found.");
        } else {
            characterIndex = characterDatabase.findCharacter(searchName);
            searchPage.setVisible(false);
            viewCharacter(characterIndex);
        }
    }

    // EFFECTS: provides basic information about Warhammer 40,000
    public void legend() {
        printLegend();
        frameSetUp(legendPage);
        Label l1 = new Label("Warhammer 40,000 factions:");
        l1.setFont(new Font("Monospaced", Font.BOLD, 16));
        l1.setBounds(10, 0, WIDTH, 50);
        legendPage.add(l1);
        Label l2 = new Label("Imperium Of Man");
        l2.setFont(new Font("Monospaced", Font.BOLD, 14));
        l2.setBounds(10, 50, WIDTH, 50);
        legendPage.add(l2);
        Label l3 = new Label("Chaos");
        l3.setFont(new Font("Monospaced", Font.BOLD, 14));
        l3.setBounds(10, 100, WIDTH, 50);
        legendPage.add(l3);
        Label l4 = new Label("Aeldari");
        l4.setFont(new Font("Monospaced", Font.BOLD, 14));
        l4.setBounds(10, 150, WIDTH, 50);
        legendPage.add(l4);
        getMainMenuButton(legendPage);
        displayFrame(legendPage, mainMenuPage);
    }

    // EFFECTS: prints basic information about Warhammer 40,000 to the terminal
    public void printLegend() {
        System.out.println("Warhammer 40,000 factions:\n");
        System.out.println("Imperium Of Man");
        System.out.println("  - Primarchs");
        System.out.println("  - Adeptus Astartes");
        System.out.println("  - Adeptus Custodes");
        System.out.println("  - Astra Militarum");
        System.out.println("  - Adepta Sororitas");
        System.out.println("  - Adeptus Mechanicus");
        System.out.println("Chaos");
        System.out.println("  - Khorne");
        System.out.println("  - Tzeentch");
        System.out.println("  - Nurgle");
        System.out.println("  - Slaanesh");
        System.out.println("  - Chaos Undivided");
        System.out.println("Aeldari");
        System.out.println("Orks");
        System.out.println("Tyranids");
        System.out.println("T'au");
    }

    /*
     * MODIFIES: this
     * EFFECTS: Loads CharacterDatabase from save file. If successful, indicate so with given label.
     */
    public void load(JLabel label) {
        try {
            characterDatabase = jsonReader.read();
            System.out.println("Loaded characters from " + JSON_STORE);
            label.setText("Loaded characters from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from " + JSON_STORE);
            label.setText("Unable to read from " + JSON_STORE);
        }
    }

    // EFFECTS: displays information the character with given index
    @SuppressWarnings("methodlength")
    public void viewCharacter(int index) {
        Character character = characterDatabase.getCharacters().get(index);
        System.out.println("Currently viewing: " + character.getName() + "\n");
        characterViewPage.dispose();
        characterViewPage = new JFrame();
        frameSetUp(characterViewPage);
        characterViewPage.add(getChapterMarking(character));
        characterNameLabel(characterViewPage);
        Label factionLabel = new Label("Faction: " + character.getFaction());
        factionLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        factionLabel.setBounds(10, 50, WIDTH, 50);
        characterViewPage.add(factionLabel);
        Label subfactionLabel = new Label("Subfaction: " + character.getSubFaction());
        subfactionLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        subfactionLabel.setBounds(10, 100, WIDTH, 50);
        characterViewPage.add(subfactionLabel);
        Label chapterLabel = new Label("Chapter: " + character.getChapter());
        chapterLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        chapterLabel.setBounds(10, 150, WIDTH, 50);
        characterViewPage.add(chapterLabel);
        Label statusLabel = new Label("Status: " + character.getStatus());
        statusLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        statusLabel.setBounds(10, 200, WIDTH, 50);
        characterViewPage.add(statusLabel);
        getMainMenuButton(characterViewPage);
        JButton previousButton = new JButton("Previous");
        previousButton.setBounds(210, HEIGHT - 100, 100, 50);
        previousButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                previousCharacter();
            }
		});
        characterViewPage.add(previousButton);
        JButton nextButton = new JButton("Next");
        nextButton.setBounds(310, HEIGHT - 100, 100, 50);
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nextCharacter();
            }
		});
        characterViewPage.add(nextButton);
        JButton editButton = new JButton("Edit");
        editButton.setBounds(410, HEIGHT - 100, 100, 50);
        editButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                characterViewPage.setVisible(false);
                editOptionsInit();
            }
		});
        characterViewPage.add(editButton);
        JButton removeButton = new JButton("Remove");
        removeButton.setBounds(510, HEIGHT - 100, 100, 50);
        removeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                characterViewPage.setVisible(false);
                removeCharacter();
            }
        });
        characterViewPage.add(removeButton);
        JLabel quoteLabel = new JLabel("", SwingConstants.CENTER);
        quoteLabel.setFont(new Font("Monospaced", Font.BOLD, 12));
        quoteLabel.setBounds((WIDTH / 2) - 475, HEIGHT - 200, 950, 50);
        characterViewPage.add(quoteLabel);
        JButton quoteButton = new JButton("Quote");
        quoteButton.setBounds(610, HEIGHT - 100, 100, 50);
        quoteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                getCharacterQuote(quoteLabel);
            }
        });
        characterViewPage.add(quoteButton);
        displayFrame(characterViewPage, mainMenuPage);
    }

    /*
     * EFFECTS: Creates an image of the given character's chapter, then makes the image a JLabel. Returns this JLabel.
     *          If the given character has no specified chapter, or its chapter has no supported image, return empty
     *          JLabel.
     */
    public JLabel getChapterMarking(Character character) {
        String directory;
        switch (character.getChapter()) {
            case "Ultramarines":
                directory = "./data/Ultramarines.png";
                break;
            case "Blood Angels":
                directory = "./data/BloodAngels.png";
                break;
            case "Imperial Fists":
                directory = "./data/ImperialFists.png";
                break;
            case "Luna Wolves":
                directory = "./data/LunaWolves.png";
                break;
            default:
                JLabel emptyLabel = new JLabel();
                return emptyLabel;
        }
        Image image = new ImageIcon(directory).getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel chapterMarking = new JLabel(new ImageIcon(image));
        chapterMarking.setBounds(WIDTH - 220, (HEIGHT / 2) - 100, 200, 200);
        return chapterMarking;
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates a button to return to the main menu, and adds button to the given frame
     */
    public void getMainMenuButton(JFrame frame) {
        JButton mainMenuButton = new JButton("Return to menu");
        mainMenuButton.setBounds(10, HEIGHT - 100, 200, 50);
        mainMenuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                System.out.println("\nBack to main menu.");
                menu();
            }
		});
        frame.add(mainMenuButton);
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates a label that displays the current character's name, then adds label to the given frame.
     *          The label will be placed on the upper left corner of the frame it is added to.
     */
    public void characterNameLabel(JFrame frame) {
        Character character = characterDatabase.getCharacters().get(characterIndex);
        
        Label nameLabel = new Label(character.getName());
        nameLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        nameLabel.setBounds(10, 0, WIDTH, 50);

        frame.add(nameLabel);
    }

    /*
     * MODIFIES: this
     * EFFECTS: if there is another character following the current in the current list, display it.
     *          If already viewing last character in list, loop back to the beginning of the list and
     *          display the first character.
     */
    public void nextCharacter() {
        System.out.println();

        if (characterIndex >= characterDatabase.getCharacters().size() - 1) {
            characterIndex = 0;
            viewCharacter(characterIndex);
        } else {
            characterIndex++;
            viewCharacter(characterIndex);
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: if there is another character preceding the current in the current list, display it.
     *          If already viewing first character in list, loop back to the end of the list and
     *          display the last character.
     */
    public void previousCharacter() {
        System.out.println();
        
        if (characterIndex <= 0) {
            characterIndex = characterDatabase.getCharacters().size() - 1;
            viewCharacter(characterDatabase.getCharacters().size() - 1);
        } else {
            characterIndex--;
            viewCharacter(characterIndex);
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: initializes the graphics for the editOptionsPage, and displays available fields to edit.
     */
    @SuppressWarnings("methodlength")
    public void editOptionsInit() {
        editOptionsPage.dispose();
        editOptionsPage = new JFrame();
        frameSetUp(editOptionsPage);
        characterNameLabel(editOptionsPage);
        JButton nameButton = new JButton("Edit name");
        nameButton.setBounds(10, 100, 200, 50);
        nameButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editTextboxInit("name");
            }
		});
        editOptionsPage.add(nameButton);
        JButton factionButton = new JButton("Edit faction");
        factionButton.setBounds(10, 170, 200, 50);
        factionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editTextboxInit("faction");
            }
		});
        editOptionsPage.add(factionButton);
        JButton subFactionButton = new JButton("Edit subfaction");
        subFactionButton.setBounds(10, 240, 200, 50);
        subFactionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editTextboxInit("subfaction");
            }
		});
        editOptionsPage.add(subFactionButton);
        JButton chapterButton = new JButton("Edit chapter");
        chapterButton.setBounds(10, 310, 200, 50);
        chapterButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editTextboxInit("chapter");
            }
		});
        editOptionsPage.add(chapterButton);
        JButton statusButton = new JButton("Edit status");
        statusButton.setBounds(10, 380, 200, 50);
        statusButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editTextboxInit("status");
            }
		});
        editOptionsPage.add(statusButton);
        JButton addQuoteButton = new JButton("Add quote");
        addQuoteButton.setBounds(230, 100, 200, 50);
        addQuoteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editTextboxInit("quote");
            }
		});
        editOptionsPage.add(addQuoteButton);
        getMainMenuButton(editOptionsPage);
        editOptionsPage.setLayout(null);
        editOptionsPage.setVisible(true);
    }

    /*
     * MODIFIES: this
     * EFFECTS: initializes the graphics for the editTextboxPage, and displays a textbox for user
     *          to enter a new value for the chosen field to edit. 
     */
    public void editTextboxInit(String fieldToEdit) {
        editTextboxPage.dispose();
        editTextboxPage = new JFrame();
        frameSetUp(editTextboxPage);
        JLabel instructionLabel = new JLabel("Enter new " + fieldToEdit, SwingConstants.CENTER);
        instructionLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        instructionLabel.setBounds((WIDTH / 2) - 100, (HEIGHT / 2) - 85, 200, 50);
        editTextboxPage.add(instructionLabel);
        JTextField textbox = new JTextField(1);
        textbox.setBounds((WIDTH / 2) - 150, (HEIGHT / 2) - 25, 300, 50);
        editTextboxPage.add(textbox);
        JButton enterButton = new JButton("Enter");
        enterButton.setBounds((WIDTH / 2) - 100, (HEIGHT / 2) + 35, 200, 50);
        enterButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editCharacter(fieldToEdit, textbox);
            }
		});
        editTextboxPage.add(enterButton);
        displayFrame(editTextboxPage, editOptionsPage);
    }

    /*
     * MODIFIES: this
     * EFFECTS: changes value of given field to current value in textbox
     */
    public void editCharacter(String fieldToEdit, JTextField textbox) {
        Character character = characterDatabase.getCharacters().get(characterIndex);
        switch (fieldToEdit) {
            case "name":
                character.setName(textbox.getText());
                break;
            case "faction":
                character.setFaction(textbox.getText());
                break;
            case "subfaction":
                character.setSubfaction(textbox.getText());
                break;
            case "chapter":
                character.setChapter(textbox.getText());
                break;
            case "status":
                character.setStatus(textbox.getText());
                break;
            case "quote":
                addQuote(textbox.getText());
                break;
        }

        editTextboxPage.setVisible(false);
        viewCharacter(characterIndex);
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds given quote to current character's list of quotes
     */
    public void addQuote(String quote) {
        Character currentCharacter = characterDatabase.getCharacters().get(characterIndex);

        currentCharacter.addQuote(quote);
    }

    // EFFECTS: Displays a random quote of current character with given label, if any.
    public void getCharacterQuote(JLabel label) {
        Character currentCharacter = characterDatabase.getCharacters().get(characterIndex);
        
        if (currentCharacter.getQuotes().isEmpty()) {
            System.out.println("No quotes found.");
            label.setText("No quotes found.");
        } else {
            int quotesSize = currentCharacter.getQuotes().size();
            String quote = currentCharacter.getQuote(ra.nextInt(quotesSize));
            System.out.println("\"" + quote + "\" - " + currentCharacter.getName());
            label.setText("\"" + quote + "\" - " + currentCharacter.getName());
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: quits the player
     */
    @SuppressWarnings("methodlength")
    public void quit() {
        frameSetUp(quitPage);
        JButton saveButton = new JButton("Save to file");
        saveButton.setBounds((WIDTH / 4), (HEIGHT / 2) - 150, (WIDTH / 2), 50);
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                save();
                System.out.println("Saved, quitting database...");
                printLog(EventLog.getInstance());
                System.exit(0);
            }
        });
        quitPage.add(saveButton);
        JButton quitButton = new JButton("Quit without saving");
        quitButton.setBounds((WIDTH / 4), (HEIGHT / 2) - 100, (WIDTH / 2), 50);
        quitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Quitting database without saving...");
                printLog(EventLog.getInstance());
                quitPage.setVisible(false);
                System.exit(0);
            }
		});
        quitPage.add(quitButton);
        getMainMenuButton(quitPage);
        displayFrame(quitPage, mainMenuPage);
    }

    /*
     * EFFECTS: Saves characters currently in CharacterDatabase to file.
     */
    public void save() {
        try {
            jsonWriter.open();
            jsonWriter.write(characterDatabase);
            jsonWriter.close();
            System.out.println("Saved characters to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to " + JSON_STORE);
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: sets up the minimum size, default close operation, and relative location of given frame.
     */
    public void frameSetUp(JFrame frame) {
        frame.setMinimumSize(new Dimension(WIDTH, HEIGHT));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        setUpQuittingOperations(frame);
    }

    /*
     * EFFECTS: prints log of all saved events to console 
     */
    public void printLog(EventLog log) {
        for (Event event : log) {
            System.out.println(event.toString() + "\n");
        }
    }

    /*
    // EFFECTS: displays a list of main menu commands in the terminal 
    public void printMenu() {
        System.out.println("\n-------------------");
        System.out.println("Commands available:");
        System.out.println("-------------------\n");

        System.out.println("v - View all characters");
        System.out.println("a - Create new character and add to database");
        System.out.println("r - Remove character from database");
        System.out.println("s - Search for character by name");
        System.out.println("f - Filter for characters from a specific faction");
        System.out.println("l - Legend");
        System.out.println("o - Load characters into database from file");
        System.out.println("q - Quit database");
    }
    
    // EFFECTS: displays a list of commands regarding the character currently viewing
    public void printCharacterMenuCommands() {
        System.out.println("\n-----------------------------");
        System.out.println("Character commands available:");
        System.out.println("-----------------------------\n");

        System.out.println("n - Next character");
        System.out.println("p - Previous character");
        System.out.println("e - Edit character");
        System.out.println("a - Add quote to character");
        System.out.println("q - Get random quote from character");
        System.out.println("r - Return to main menu");
    }

    // EFFECTS: filter for characters of given faction in CharacterDatabase, and list out such characters in the
    //          order that they are added to the database.
    public void filterCharacter() {
        boolean emptyFactionName = true;
        String input = "";
        while (emptyFactionName) {
            System.out.print("Filter by faction: ");
            input = kb.next();
            System.out.println();

            if (input.length() != 0) {
                emptyFactionName = false;
            }
        }
        if (characterDatabase.filterCharacter(input).isEmpty()) {
            System.out.println("No character from such faction is found.");
        } else {
            ArrayList<Character> filteredList = (characterDatabase.filterCharacter(input));
            int index = 1;
            for (Character c : filteredList) {
                System.out.println(index + ". " + c.getName());
                index++;
            }
        }
    }
    */
}