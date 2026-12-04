package Game;

public class Guard extends NPC {
    public Guard() {
        super("guard");
    }

    @Override
    public String give(Item pItem) {
        if (!"meal".equals(pItem.getName())) {
            return "The guard has no interest in that, he only wants the meal.";
        }

        if (Game.inventory.get("meal") != pItem) {
            return "You try to give him the meal but it is not in your inventory.";
        }

        Game.inventory.remove("meal");
        if (Game.currentRoom.getExit(Direction.UP).isRoomLocked()) {
            Game.currentRoom.getExit(Direction.UP).unlockRoom();
            return "Thanks, the spire is now unlocked, go up and see the scholar.";
        }

        return "Thanks for a second dinner, but I can't unlock the door twice.";
    }

    @Override
    public String talk() {
        if (Game.isRoyalty()) {
            return say("What will the king think if he sees you wearing that?");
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

    public String conversationLookup(int pConversationIndex) {
        String conversation;
        switch (pConversationIndex) {
            case 0 -> conversation = "Hello! I cannot let you past. It is my job to guard this door, but I am so hungry, I could really use a meal.";
            case 1 -> conversation = "Back again? What do you need to know?";
            case 2 -> conversation = "The dining hall is just south of here, but I cannot leave my post.";
            case 3 -> conversation = "All I want is a meal.";
            default -> conversation = "Invalid conversation.";
        }
        return conversation;
    }

    public String optionsLookup(int pOptionsIndex) {
        String option;
        switch (pOptionsIndex) {
            case 1 -> option = "Where can I get a meal?";
            case 2 -> option = "How do I get past you?";
            case 3 -> option = "I'll bring you a meal.";
            case 4 -> option = "Where is the dining hall?";
            case 5 -> option = "Why do you want a meal?";
            case 6 -> option = "I have the meal.";
            case 7 -> option = "I have nothing else to say.";
            default -> option = "";
        }
        return option;
    }

    public String responseLookup(int pResponseIndex) {
        String response;
        switch (pResponseIndex) {
            case 0 -> response = "Come back when you have something for me to eat.";
            case 1 -> response = "The dining hall is south of here.";
            case 2 -> response = "Bring me a meal from the dining hall, and I'll unlock the spire for you.";
            case 3 -> response = "Go south from here to reach the dining hall. Take a meal and bring it back to me.";
            case 4 -> response = "All I want is a meal, but I cannot leave my post. Please bring me one.";
            case 5 -> response = "Give it to me, Im starving. Then Ill let you up.";
            case 6 -> response = "All right. Bring me a meal when you're ready.";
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

        int choice = getResponse(conversationLookup(0), options);
        switch (choice) {
            case 1 -> {
                setConversationNumber(2);
                return responseLookup(1);
            }
            case 2 -> {
                setConversationNumber(3);
                return responseLookup(2);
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

    public String getConversation1() {
        String[] options = {
            optionsLookup(4),
            optionsLookup(5),
            optionsLookup(6),
            optionsLookup(7)
        };

        int choice = getResponse(conversationLookup(1), options);
        switch (choice) {
            case 1 -> {
                setConversationNumber(2);
                return responseLookup(3);
            }
            case 2 -> {
                setConversationNumber(3);
                return responseLookup(4);
            }
            case 3 -> {
                return responseLookup(5);
            }
            case 4 -> {
                setConversationNumber(1);
                return responseLookup(6);
            }
            default -> {
                return "Please input 1, 2, 3, or 4.";
            }
        }
    }

    public String getConversation2() {
        String[] options = {
            optionsLookup(3),
            optionsLookup(7)
        };

        int choice = getResponse(conversationLookup(2), options);
        switch (choice) {
            case 1 -> {
                setConversationNumber(1);
                return responseLookup(0);
            }
            case 2 -> {
                setConversationNumber(1);
                return responseLookup(6);
            }
            default -> {
                return "Please input 1 or 2.";
            }
        }
    }

    public String getConversation3() {
        String[] options = {
            optionsLookup(1),
            optionsLookup(3),
            optionsLookup(7)
        };

        int choice = getResponse(conversationLookup(3), options);
        switch (choice) {
            case 1 -> {
                setConversationNumber(2);
                return responseLookup(1);
            }
            case 2 -> {
                setConversationNumber(1);
                return responseLookup(0);
            }
            case 3 -> {
                setConversationNumber(1);
                return responseLookup(6);
            }
            default -> {
                return "Please input 1, 2, or 3.";
            }
        }
    }
}
