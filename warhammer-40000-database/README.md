# My Personal Project

## Project Proposal

*What will the application do?*  
The application is a database that allows the user to view information of characters in the Warhammer 40,000 universe. Characters can be filtered by their name and the faction they belong to. The user may also add new character profiles to the database. A profile may store information such as name, a simple description, status (dead, alive, or unknown), affiliated faction, and sub-faction.

Upon closing the application, any user-added characters profiles will be saved.

*Who will use it?*  
Anyone who is interested in the Warhammer 40,000 universe. This application may be generalized to store information of any book or movie character, or even real individuals.

*Why is this project of interest to you?*  
I am interested in the universe of Warhammer 40,000. Realising that the number of characters in the lore is massive and ever-increasing, I decided that a database (with a search/filter feature) would be very useful. If one wants to quickly explore some of the characters that belong to a specific faction, they can use a filter when searching within the database. 

> Warhammer 40,000 is originally a minature wargame published by Games Workshop in 1987, simply called Warhammer. Over time, it has expanded from just a tabletop game to books, animations, and video games. Some hobbyists spend money and time painting minatures. Others, like myself, enjoy reading stories about the enormous and captivating lore. 

## User Stories

As a user, I want to be able to add a character to the database of Warhammer 40,000 characters.  
For example, a user may want to add a character called "Titus", belonging to the faction "Imperium Of Man" and the subfaction "Adeptus Astartes".

As a user, I want to be able to view all characters, including both built-in and user-made character profiles within the database.  

As a user, I want to be able to edit existing character profiles within the database. For example, changing names, changing factions, or adding quotes.

As a user, I want to be able to remove existing characters from the database.

As a user, I want to be able to search for a specific character within the database by name.

As a user, upon quitting the database, I want to decide whether or not to save newly-created characters in the current session.

As a user, I want to be able to load a list of characters into the database.

## Instructions for End User

- You can add a new character by pressing the 'Create character' button in the main menu, and go through a character-creation procedure to complete adding the character. To add another character, you would repeat the same process.
- You can view all characters that are currently in the database by pressing the 'View characters' button in the main menu.
- You can search for a character (by its name) by pressing the 'Search' button in the main menu.
- You can locate visual components (images) across different pages on the database, for example, the background image of the welcome page, which is displayed every time the application starts up.
- You can save the state of the database by pressing the 'Quit' button in the main menu, then pressing the 'Save to file' button. To quit without saving, you may press the 'Quit without saving' button instead.
- You can reload the state of the database by pressing the 'Load File' button in the main menu.

## Image Citations

- [Background image of welcome page](https://wall.alphacoders.com/big.php?i=810189)
- [Warhammer 40,000 logo in main menu](https://spikeybits.com/guides/warhammer-40k-logos-guide/)
- [Ultramarines chapter marking](https://www.google.com/url?sa=i&url=https%3A%2F%2Fcommons.wikimedia.org%2Fwiki%2FFile%3AUltramarine.png&psig=AOvVaw2HYhF97ngOwme0WjgdBrl0&ust=1742751249371000&source=images&cd=vfe&opi=89978449&ved=0CBEQjRxqFwoTCKCw4LucnowDFQAAAAAdAAAAABAE)
- [Blood Angels chapter marking](https://www.google.com/url?sa=i&url=https%3A%2F%2Fwww.deviantart.com%2Fshawnpleil%2Fart%2FBlood-Angels-Insignia-1161081837&psig=AOvVaw1G5syoD_yLFLmYHujIODT3&ust=1742751297942000&source=images&cd=vfe&opi=89978449&ved=0CBQQjRxqFwoTCPil492cnowDFQAAAAAdAAAAABAE)
- [Imperial Fists chapter marking](https://www.google.com/url?sa=i&url=https%3A%2F%2Fwww.pinterest.com%2Fpin%2F430516045637305253%2F&psig=AOvVaw0ZMMUORwyBNDO2AR8eztnR&ust=1742752500433000&source=images&cd=vfe&opi=89978449&ved=0CBQQjRxqFwoTCKDarI-hnowDFQAAAAAdAAAAABAE)
- [Luna Wolves legion marking](https://www.deviantart.com/drdraze/art/Luna-Wolves-Chapter-Badge-Colour-446989523)

## Phase 4: Task 2
Example of logged events:

Fri Mar 28 17:34:17 PDT 2025  
Added Horus to database.

Fri Mar 28 17:34:35 PDT 2025  
Failed to find "Steve" in database.

Fri Mar 28 17:34:42 PDT 2025  
Successfully found Loken.

Fri Mar 28 17:34:59 PDT 2025  
Added quote for Loken.

Fri Mar 28 17:35:10 PDT 2025  
Added Lok Tin to database.

Fri Mar 28 17:35:12 PDT 2025  
Removed Lok Tin from database.

## Phase 4: Task 3

If given more time, I may refactor out some responsibilities from the **DatabasePlayer**, and put them into new methods (in the same class) or entirely new classes (in the ui package). This may be done to reduce repetition present in **DatabasePlayer**. For example, in the **menu** method, six buttons are instantiated in a similar manner. Instead, I could create a new method that takes in a button location, button dimensions, and an ActionListener as parameters, to instantiate a JButton accordingly. In the **menu** method, I would call this new method six times to create the six required buttons. The same procedure can be used for the repetitive instantiation of other components, such as the various JLabels and JTextfields in **addCharacterInit** and **viewCharacter** methods.