package Game;

public class Mirror extends Item {
    public Mirror() {
        super("mirror", g_HEAVY);
    }

    @Override
    public String uniqueCommand(String pCommand) {
        if (!pCommand.equals("look")) {
            return null;
        }

        if (Game.isRoyalty()) {
            return "Your reflection now looks powerful, as that crown exudes authority.";
        }
        return "You see your reflection in the dusty mirror.";
    }
}
