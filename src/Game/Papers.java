package Game;

public class Papers extends Item {
    public Papers() {
        super("papers", g_NOTHEAVY);
    }

    @Override
    public String read() {
        return "You read the scholars notes but you don't understand any of it. You are not very smart.";
    }

    @Override
    public String uniqueCommand(String pCommand) {
        if (pCommand.equals("read")) {
            return read();
        }
        return null;
    }
}
