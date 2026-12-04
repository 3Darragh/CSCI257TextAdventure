package Game;

public class Saddle extends Item {
    private static boolean isRidingHorse;

    public Saddle() {
        super("saddle", g_NOTHEAVY);
        isRidingHorse = false;
    }

    public static boolean isRidingHorse() {
        return isRidingHorse;
    }

    @Override
    public String uniqueCommand(String pCommand) {
        if (pCommand.equals("get on")) {
            if (Game.inventory.get(getName()) != this) {
                return "You need the saddle in your inventory to ride the horse.";
            }
            if (Game.currentRoom.getNPC("horse") == null) {
                return "There is no horse here to ride.";
            }
            if (isRidingHorse) {
                return "You are already riding the horse.";
            }

            isRidingHorse = true;
            return "You are now riding the horse.";
        }

        if (pCommand.equals("get off")) {
            if (Game.inventory.get(getName()) != this) {
                return "You need the saddle in your inventory to get off the horse.";
            }
            if (!isRidingHorse) {
                return "You are not riding the horse.";
            }

            isRidingHorse = false;
            return "You get off the horse.";
        }
        return null;
    }
}
