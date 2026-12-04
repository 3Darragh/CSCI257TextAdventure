package Game;

public class ThroneChair extends Item {
    
    public ThroneChair() {
        super("thronechair", g_HEAVY);
    }

    public String sit() {
        if (Game.isSitting) {
            return "You are already sitting.";
        }

        Game.isSitting = true;
        return "You sit on the throne.";
    }

    public String stand() {
        if (!Game.isSitting) {
            return "You are not sitting.";
        }

        Game.isSitting = false;
        return "You stand up from the throne.";
    }

    @Override
    public String uniqueCommand(String pCommand) {
        if (pCommand.equals("sit")) {
            return sit();
        }
        if (pCommand.equals("stand")) {
            return stand();
        }
        return null;
    }
}