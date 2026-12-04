package Game;

public class Crown extends Item {
    private boolean isOnHead;

    public Crown() {
        super("crown", g_NOTHEAVY);
    }

    public String wear() {
        if (isOnHead) {
            return "You are already wearing the crown.";
        } else {
        isOnHead = true;
        return "You put on the crown. You feel like a king";
        }
    }

    public String takeOff() {
        if (!isOnHead) {
            return "You are not wearing the crown.";
        } else {
        isOnHead = false;
        return "You take off the crown. The feeling of power leaves you.";
        }
    }

    public boolean isWorn() {
        return isOnHead;
    }

    @Override
    public String uniqueCommand(String pCommand) {
        if ("wear".equals(pCommand)) {
            if (Game.inventory.get(getName()) != this) {
                return "You do not have the crown.";
            }
            return wear();
        }
        if ("takeoff".equals(pCommand)) {
            if (Game.inventory.get(getName()) != this) {
                return "You do not have the crown.";
            }
            return takeOff();
        }
        return null;
    }
}