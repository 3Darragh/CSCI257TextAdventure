package Game;

import java.util.ArrayList;

public class World {
	private static Room grounds;
	private static Room stables;
	private static Room quarters;
	private static Room hall;
	private static Room spire;
	private static Room throne;

	public static ArrayList<Room> roomList;

	public World() {
		grounds = new Room("The Castle Grounds: ");
		stables = new Room("The Stables: ");
		quarters = new Room("The Living Quarters: ");
		hall = new Room("The Dining Hall: ");
		spire = new Room("The Spire: ");
		throne = new Room("The Throne Room: ");

		roomList = new ArrayList<>(6);
		roomList.add(grounds);
		roomList.add(stables);
		roomList.add(quarters);
		roomList.add(hall);
		roomList.add(spire);
		roomList.add(throne);
	}
	
	public static Room buildWorld() {
		new World();
		
		// Grounds Exits.
		grounds.setExit(stables, Direction.WEST);
		grounds.setExit(quarters, Direction.SOUTH);
		
		// Stables Exits.
		stables.setExit(grounds, Direction.EAST);
		stables.setExit(hall, Direction.SOUTH);
		stables.setExit(spire, Direction.UP);
		
		// Quarters Exits.
		quarters.setExit(grounds, Direction.NORTH);
		quarters.setExit(hall, Direction.WEST);
		
		// Hall Exits.
		hall.setExit(quarters, Direction.EAST);
		hall.setExit(stables, Direction.NORTH);
		hall.setExit(throne, Direction.SOUTH);

		// Spire Exits.
		spire.setExit(stables, Direction.DOWN);
		
		// Throne Room Exits. 
		throne.setExit(hall, Direction.NORTH);

		// Item Creation.
		Meal meal = new Meal();
		Saddle saddle = new Saddle();
		Papers papers = new Papers();
		Mirror mirror = new Mirror();
		ThroneChair throneChair = new ThroneChair();
		Crown crown = new Crown();

		// Item Addition.
		hall.addItem("meal", meal);
		stables.addItem("saddle", saddle);
		quarters.addItem("papers", papers);
		quarters.addItem("mirror", mirror);
		throne.addItem("throne", throneChair);
		throne.addItem("crown", crown);

		// NPC Creation.
		NPC king = new King();
		NPC scholar = new Scholar();
		NPC horse = new Horse();
		NPC guard = new Guard();

		// NPC Addition.
		grounds.addNPC("king", king);
		spire.addNPC("scholar", scholar);
		stables.addNPC("horse", horse);
		stables.addNPC("guard", guard);

		// Lock Rooms.
		spire.lockRoom();
		throne.lockRoom();
		
		return grounds;
	}
}