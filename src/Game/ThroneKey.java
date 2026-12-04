package Game;

public class ThroneKey extends Item {
    public ThroneKey() {
        super("thronekey", g_NOTHEAVY);
    }

    @Override
    public String use() {
        if (Game.currentRoom.getName().equals("The Dining Hall: ") &&
            Game.currentRoom.getExit(Direction.SOUTH).isRoomLocked()) {
            Game.currentRoom.getExit(Direction.SOUTH).unlockRoom();
            return "You have unlocked the throne room!";
        }
        return "";
    }
}