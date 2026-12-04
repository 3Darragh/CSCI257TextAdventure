package Game;

public class Scholar extends NPC {
    public boolean hasPapers;

    public Scholar() {
        super("Scholar");
        hasPapers = false;
    }

    @Override
    public String give(Item pItem) {
        if ("papers".equals(pItem.getName())) {
            if (Game.inventory.get("papers") != pItem) {
                return "You try to give the scholar his papers but it is not in your inventory.";
            }
            if (hasPapers) {
                return "The scholar already has his papers.";
            }

            hasPapers = true;
            Game.inventory.remove("papers");

            ThroneKey thronekey = new ThroneKey();
            Game.inventory.put("thronekey", thronekey);

            return "You have given the scholar his papers and he has given you his key to the throne room.";
        }

        if ("meal".equals(pItem.getName())) {
            if (Game.inventory.get("meal") != pItem) {
                return "You try to give the scholar a meal but it is not in your inventory.";
            }

            Game.inventory.remove("meal");
            return "You have given the scholar a meal. You can get another from the dining hall.";
        }

        return "The scholar only wants his papers or a meal. He doesn't want anything else.";
    }

    @Override
    public String talk() {
        if (Game.isRoyalty()) {
            return say("You shouldn't wear that, what are you doing?");
        }

        String response;
        switch (getConversationNumber()) {
            case 0 -> response = getConversation0();
            case 1 -> response = getConversation1();
            case 2 -> response = getConversation2();
            case 3 -> response = getConversation3();
            default -> response = "";
        }
        return say(response);
    }

    public String converstaionLookup(int pConversationIndex) {
        String conversation;
        switch (pConversationIndex) {
            case 0 -> conversation = "Hello there! How did you get up here?"; // First interaction.
            case 1 -> conversation = "Welcome back, what's on your mind now?"; // Reset conversation.
            case 3 -> conversation = "Did you find my papers yet?"; // Follow up.
            case 4 -> conversation = "Do you still need help finding the living quarters?"; // Case 4 followup.
            default -> conversation = "Invalid conversation.";
        }
        return conversation;
    }

    public String optionsLookup(int pOptionsIndex) {
        String option;
        switch (pOptionsIndex) {
            case 1 -> option = "I paid off the guard.";
            case 2 -> option = "The horse let me in.";
            case 3 -> option = "I came up the stairs from the stables.";
            case 4 -> option = "Where is the living quarters?";
            case 5 -> option = "How do I get into the throne room?";
            case 6 -> option = "Yes, I found your papers.";
            case 7 -> option = "No, I haven't found them yet.";
            case 8 -> option = "I still need help finding the living quarters.";
            case 9 -> option = "No, that's all for now.";
            default -> option = "";
        }
        return option;
    }

    public String responseLookup(int pResponseIndex) {
        String response;
        switch (pResponseIndex) {
            case 0 -> response = "Come back with more questions, or when you find my papers.";
            case 1 -> response = "The guard is stupid and deserves to be fired. Anyways why are you here?";
            case 2 -> response = "I'm not falling for that, but I don't care. Anyways where are you here?";
            case 3 -> response = "You came up the stairs from the stables. What can I help you with?";
            case 4 -> response = "From here, go down to the stables, south to the dining hall, then east.";
            case 5 -> response = "The throne room is south of the dining hall. I have the key, but I'll give it to you only if you bring me my research papers from the living quarters.";
            case 6 -> response = "Excellent! Give me the papers, and I'll give you the key to the throne room.";
            case 7 -> response = "My papers are in the living quarters. Bring them to me, and I'll give you the key to the throne room.";
            default -> response = "";
        }
        return response;
    }

    public String getConversation0() {
        String[] options = { 
            optionsLookup(1), 
            optionsLookup(2), 
            optionsLookup(3) 
        };

        int choice = getResponse(converstaionLookup(0), options);
        switch (choice) {
            case 1 -> {
                setConversationNumber(1);
                return responseLookup(1);
            }
            case 2 -> {
                setConversationNumber(1);
                return responseLookup(2);
            }
            case 3 -> {
                setConversationNumber(1);
                return responseLookup(3);
            }
            default -> {
                return "Please input 1, 2, or 3.";
            }
        }
    }

    public String getConversation1() {
        String[] options = {
            optionsLookup(4),
            optionsLookup(5),
            optionsLookup(9)
        };

        int choice = getResponse(converstaionLookup(1), options);
        switch (choice) {
            case 1 -> {
                setConversationNumber(2);
                return responseLookup(4);
            }
            case 2 -> {
                setConversationNumber(3);
                return responseLookup(5);
            }
            case 3 -> {
                setConversationNumber(1);
                return responseLookup(0);
            }
            default -> {
                return "Please input 1, 2, or 3.";
            }
        }
    }

    public String getConversation2() {
        String[] options = {
            optionsLookup(8),
            optionsLookup(9)
        };

        int choice = getResponse(converstaionLookup(4), options);
        switch (choice) {
            case 1 -> {
                return responseLookup(4);
            }
            case 2 -> {
                setConversationNumber(1);
                return responseLookup(0);
            }
            default -> {
                return "Please input 1 or 2.";
            }
        }
    }

    public String getConversation3() {
        String[] options = {
            optionsLookup(6),
            optionsLookup(7)
        };

        int choice = getResponse(converstaionLookup(3), options);
        switch (choice) {
            case 1 -> {
                setConversationNumber(1);
                return responseLookup(6);
            }
            case 2 -> {
                setConversationNumber(1);
                return responseLookup(7);
            }
            default -> {
                return "Please input 1 or 2.";
            }
        }
    }
}
