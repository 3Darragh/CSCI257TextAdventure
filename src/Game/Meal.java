package Game;

public class Meal extends Item {
    public Meal() {
        super("meal", g_NOTHEAVY);
    }

    @Override
    public String uniqueCommand(String pCommand) {
        if (!pCommand.equals("eat")) {
            return null;
        }

        if (Game.inventory.get(getName()) != this) {
            return "You do not have a meal to eat.";
        }

        Game.inventory.remove(getName());
        Game.fed = true;
        return "You ate the meal.";
    }
}