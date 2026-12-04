package Game;

public class King extends NPC {
    boolean hasCrown;

    public King() {
        super("king");
        hasCrown = false;
    }

    @Override
    public String give(Item pItem) {
        if ("crown".equals(pItem.getName())) {
            if (Game.inventory.get("crown") != pItem) {
                return "You try to give the king his crown but it is not in your inventory.";
            }

            hasCrown = true;
            Game.inventory.remove("crown");
            return "You have given the king his crown and completed the game.";
        }

        if ("meal".equals(pItem.getName())) {
            if (Game.inventory.get("meal") != pItem) {
                return "You try to give the king a meal but it is not in your inventory.";
            }

            Game.inventory.remove("meal");
            return "Thank you for the meal, but I still need my crown.";
        }

        return "The king only wants the crown or a meal. He doesn't want anything else.";
    }

    @Override
    public String talk() {
        if (Game.isRoyalty()) {
            return say("Why are you wearing my crown? That is disgraceful.");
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
            case 0 -> conversation = "Hello there, are you able to help me?";
            case 1 -> conversation = "Do you need me to remind you where the crown is?";
            case 2 -> conversation = "Do you want to me direct you to the throne room again?";
            case 3 -> conversation = "Do you want me to tell you where the scholar is again?";
            default -> conversation = "Invalid conversation.";
        }
        return conversation;
    }

    public String optionsLookup(int pOptionsIndex) {
        String option;
        switch (pOptionsIndex) {
            case 1 -> option = "What do you need help with?";
            case 2 -> option = "Where is the throne room?";
            case 3 -> option = "Where is the scholar?";
            case 4 -> option = "Yes, where is the crown again?";
            case 5 -> option = "Yes, where is the throne room again?";
            case 6 -> option = "Yes, where is the scholar again?";
            case 7 -> option = "No.";
            default -> option = "";
        }
        return option;
    }

    public String responseLookup(int pResponseIndex) {
        String response;
        switch (pResponseIndex) {
            case 0 -> response = "Ok, come back any time.";
            case 1 -> response = "I need my crown, but I have been locked out of the throne room. \nPlease retrieve it for me.";
            case 2 -> response = "The throne room is south of the dining hall but it is locked! \n Get the spare key from the scholar.";
            case 3 -> response = "The scholar is in the spire, but you will need to get past the guard. \nTalk to him to see what he wants.";
            case 4 -> response = "The crown is located in the throne room. \nYou will need to get the key from the scholar. \nGo to the spire.";
            case 5 -> response = "The throne room is south of the dining hall. \nYou will need the key from the scholar.";
            case 6 -> response = "The scholar is in the spire. \nYou need to get past the guard.";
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

        int choice = getResponse(options);
        switch (choice) {
            case 1 -> {
                setConversationNumber(1);
                return responseLookup(1);
            }
            case 2 -> {
                setConversationNumber(2);
                return responseLookup(2);
            }
            case 3 -> {
                setConversationNumber(3);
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
            optionsLookup(7)
        };

        int choice = getResponse(options);
        switch (choice) {
            case 1 -> {
                return responseLookup(4);
            }
            case 2 -> {
                setConversationNumber(0);
                return responseLookup(0);
            }
            default -> {
                return "Please input 1 or 2.";
            }
        }
    }

    public String getConversation2() {
        String[] options = {
            optionsLookup(5),
            optionsLookup(7)
        };

        int choice = getResponse(options);
        switch (choice) {
            case 1 -> {
                return responseLookup(5);
            }
            case 2 -> {
                setConversationNumber(0);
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

        int choice = getResponse(options);
        switch (choice) {
            case 1 -> {
                return responseLookup(6);
            }
            case 2 -> {
                setConversationNumber(0);
                return responseLookup(0);
            }
            default -> {
                return "Please input 1 or 2.";
            }
        }
    }
}