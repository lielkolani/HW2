package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] inventory;
	private int occupancy;

	public NaiveInventory() {
		this.inventory = new Collectible[INITIAL_CAPACITY];
		this.occupancy = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (occupancy == inventory.length) {
			Collectible[] newInventory = new Collectible[occupancy*2];
			for (int i = 0 ; i < occupancy ; i++) {
				newInventory[i] = inventory[i];
			}
			inventory = newInventory;
		}
		inventory[occupancy] = collectible;
		occupancy += 1;
		
	}

	@Override
	public float getTotalWeight() {
		float total = 0.0f;
		for (int i = 0; i < occupancy; i++) {
			total += inventory[i].getWeight();
		}
		return total;
	}

	@Override
	public int getCurrentCount() {
		return occupancy;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return inventory;
	}
}
