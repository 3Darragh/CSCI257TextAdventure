package Game;

public class Horse extends NPC {
    private boolean hasCrown;

    public Horse() {
        super("horse");
        hasCrown = false;
    }
    
    @Override
    public String give(Item pItem) {
        if ("meal".equals(pItem.getName())) {
            if (Game.inventory.get("meal") != pItem) {
                return "You have no way to feed the horse without a meal.";
            }

            Game.inventory.remove("meal");
            return "You had fed the horse the meal, you will need to get another from the dining hall.";
        }

        if ("crown".equals(pItem.getName())) {
            if (Game.inventory.get("crown") != pItem) {
                return "You have no way to king the horse without a crown.";
            }

            if (hasCrown) {
                return "The horse already has the crown.";
            }

            Game.inventory.remove("crown");
            hasCrown = true;

            Crown crown = new Crown();
            Game.currentRoom.addItem("crown", crown);

            return "You gave the crown to the horse, now he feels the power.";
        }

        return "The horse cannot do anything with " + pItem.getName() + " as he only has hooves.";
    }

    @Override
    public String talk() {
        String response = "neigh!";
        
        if (hasCrown) {
            response = "neigh! (royaly)";
        }

        return say(response);
    }
}