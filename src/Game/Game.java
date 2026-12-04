package Game;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;
public class Game {
	public static HashMap<String, String> roomDescriptions = new HashMap<>();
	public static Room currentRoom;
	public static HashMap<String, Item> inventory = new HashMap<>();
	public static String state = "";
	public static boolean isRunning = true;
	public static boolean isSitting = false;
	public static boolean fed = false;

	public static void runGame(String pInput) {
		// Trims and formats command.
		String input = pInput.toLowerCase().trim();
		input = input.replaceFirst("^look\\s+in\\s+", "look ");
		input = input.replaceAll("\\b(?:to|the)\\s+", "");
		if (input.isEmpty()) {
			state = "";
			return;
		}

		// Splits the input and derives the action and argument.
		String[] splitInput = input.split("\\s+");
		String action = splitInput[0];
		String argument = splitInput.length > 1 ? splitInput[1] : "";

		// If there is no argument, and it isn't a special command.
		if (argument.isEmpty()
				&& !action.equals("save")
				&& !action.equals("load")
				&& !action.equals("inventory")
				&& !action.equals("exit")) {
			state = "Most commands require an argument.";
			return;
		}

		// Switch between all usable arguments.
		switch (action) {
			case "exit" -> {
				isRunning = false;
				state = "Goodbye.";
			}
			case "go" -> state = move(argument);
			case "take" -> state = takeItem(argument);
			case "open" -> state = openItem(argument);
			case "read" -> state = readItem(argument);
			case "close" -> state = closeItem(argument);
			case "talk" -> state = talkTo(argument);
			case "use" -> state = useItem(argument);
			case "inventory" -> state = getInventoryText();
			case "save" -> state = saveGame();
			case "load" -> state = loadGame();
			case "give" -> state = giveItem(splitInput[1], splitInput[2]);
			
			default -> state = uniqueItemCommand(splitInput);
		}
	}

	// Print.
	public static void print(Object pObject) {
		System.out.println(pObject);
	}

	// Is player royal?
	public static boolean isRoyalty() {
		Item crownItem = inventory.get("crown");
		boolean isWearingCrown = crownItem instanceof Crown
				&& ((Crown) crownItem).isWorn();
		return isSitting || isWearingCrown;
	}
	
	// Move in direction if there is an exit.
	public static String move(String pDirection) {
		if (isSitting) {
			return "You must stand before you can leave the room.";
		}
		if (Saddle.isRidingHorse()) {
			return "The guard stops you from leaving, you must get off the horse.";
		}

		Direction direction;
		
		switch(pDirection) {
			case "east" -> direction = Direction.EAST;
			case "west" -> direction = Direction.WEST;
			case "north" -> direction = Direction.NORTH;
			case "south" -> direction = Direction.SOUTH;
			case "up" -> direction = Direction.UP;
			case "down" -> direction = Direction.DOWN;
			default -> direction = null;
		}
		
	    if (currentRoom.getExit(direction) != null) {
			if (currentRoom.getExit(direction).isRoomLocked() == false) {
				currentRoom = currentRoom.getExit(direction);
				return "You moved " + pDirection + ".";
			} else {
				return "The door to that room is locked.";
			}
	    } else {
	        return "You cannot move that way.";
	    }
	}

	// Take an item from currentRoom to inventory.
	public static String takeItem(String pItemName) {
	    Item item = currentRoom.getItem(pItemName);

	    if (item == null) {
	        return inaccessibleItem(pItemName);
	    } else if (item instanceof Papers && !fed) {
	        return "You look for the papers but you are too hungry to find anything. Maybe you will find it if you arent searching on an empty stomach.";
	    } else if (item.isHeavy()) {
	        return "You cannot lift the " + item.getName();
	    } else {
	        inventory.put(item.getName(), item);

			if (!item.getName().equals("meal")) {
	        	currentRoom.removeItem(pItemName);
			}
			
	        return "You took " + item.getName() + ".";
	    }
	}
	
	// Calls use if the item permits it.
	public static String useItem(String pItemName) {
		Item item = inventory.get(pItemName);
		if (item == null) {
			return inaccessibleItem(pItemName);
		}
		return item.use();
	}

	// Calls open if the item permits it.
	public static String openItem(String pItemName) {
		Item item = getActionItem(pItemName);
		if (item == null) {
			return inaccessibleItem(pItemName);
		}
		return item.open();
	}

	// Reads an item if the item permits it.
	public static String readItem(String pItemName) {
		Item item = getActionItem(pItemName);
		if (item == null) {
			return inaccessibleItem(pItemName);
		}
		String response = item.uniqueCommand("read");
		return response == null ? item.read() : response;
	}

	// Closes an item if the item permits it.
	public static String closeItem(String pItemName) {
		Item item = getActionItem(pItemName);
		if (item == null) {
			return inaccessibleItem(pItemName);
		}
		return item.close();
	}

	// Talks to an NPC.
	public static String talkTo(String pNPC) {
		NPC npc = currentRoom.getNPC(pNPC);
		return npc == null ? "Could not find " + pNPC + " in " + currentRoom.getName() + "." : npc.talk();
	}
	
	// Gives an item to an NPC if they want it.
	public static String giveItem(String pItem, String pNPC) {
		NPC npc = currentRoom.getNPC(pNPC);
		Item item = getActionItem(pItem);
		if (npc == null) {
			return "Could not find " + pNPC + " in " + currentRoom.getName() + ".";
		}
		if (item == null) {
			return inaccessibleItem(pItem);
		}
		return npc.give(item);
	}

	// Gets the item from the inventory.
	private static Item getActionItem(String pItemName) {
		Item item = currentRoom.getItem(pItemName);
		if (item == null) {
			return inventory.get(pItemName);
		}
		return item;
	}

	// Item is not accessible.
	private static String inaccessibleItem(String pItemName) {
		return "Could not find the " + pItemName + ".";
	}

	private static String uniqueItemCommand(String[] pSplitInput) {
		if (pSplitInput.length < 2) {
			return "Unknown command.";
		}

		String pItemName = pSplitInput[pSplitInput.length - 1];
		String command = String.join(" ", Arrays.copyOfRange(pSplitInput, 0, pSplitInput.length - 1));

		Item item = getActionItem(pItemName);
		if (item != null) {
			String response = item.uniqueCommand(command);
			if (response != null) {
				return response;
			}
		}

		for (Item inventoryItem : inventory.values()) {
			if (inventoryItem != item) {
				String response = inventoryItem.uniqueCommand(command);
				if (response != null) {
					return response;
				}
			}
		}
		return "Unknown command.";
	}

	// Returns the inventory in text for the GUI.
	public static String getInventoryText() {
	    if (inventory.isEmpty()) {
	        return "You do not have any items!";
	    }

	    String text = "";

	    for (Item item : inventory.values()) {
	        text += item.getName() + "\n";
	    }

	    return text;
	}

	// Gets the descriptions from Descriptions.txt and adds them to roomDescriptions.
	public static void loadRoomDescriptions() {
		try {
			Scanner fileScanner = new Scanner(new File("GameDescriptions.txt"));
			fileScanner.useDelimiter("#");
			
			// While there is a next line.
			while (fileScanner.hasNext()) {
				// Get the text for the room and split it.
				String roomText = fileScanner.next().trim();
				String[] roomLines = roomText.split("\\R", 2);
				
				// Add the first line as the key, then the rest as the descriptions.
				if (roomLines.length == 2) {
					roomDescriptions.put(roomLines[0].trim(), roomLines[1].trim());
				}
			}
			fileScanner.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
	
	// Saves the game.
	public static String saveGame() {
		if (currentRoom == null) {
			return "Could not save game: no current room.";
		}

		File saveFile = new File("saveFile.sav");
		try (ObjectOutputStream outputStream =
				new ObjectOutputStream(new FileOutputStream(saveFile))) {
			outputStream.writeObject(currentRoom);
			outputStream.writeObject(inventory);
			return "Game saved.";
		} catch (Exception ex) {
			return "Could not save game: " + ex.getMessage();
		}
	}
	
	// Loads the game.
	public static String loadGame() {
		File saveFile = new File("saveFile.sav");
		try (ObjectInputStream inputStream =
				new ObjectInputStream(new FileInputStream(saveFile))) {
			Room loadedRoom = (Room) inputStream.readObject();
			@SuppressWarnings("unchecked")
			HashMap<String, Item> loadedInventory =
					(HashMap<String, Item>) inputStream.readObject();

			currentRoom = loadedRoom;
			inventory = loadedInventory;
			return "Game loaded.";
		} catch (Exception ex) {
			return "Could not load game: " + ex.getMessage();
		}
	}
	
	public static void main(String[] pArgs) {
		GameGUI.main(pArgs);
	}
}
