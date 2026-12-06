package il.ac.tau.cs.software1.inventory;

/*
- A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] arr;
	private int size;

	public NaiveInventory() {
		this.arr = new Collectible[INITIAL_CAPACITY];
		this.size = 0;
	}

	@Override
	public void collect(Collectible item) {
		if (size == arr.length) {
			Collectible[] bigger = new Collectible[arr.length * 2];
			for (int i = 0; i < size; i++) {
				bigger[i] = arr[i];
			}
			arr = bigger;
		}
		arr[size] = item;
		size++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.0f;
		for (int i = 0; i < size; i++) {
			totalWeight += arr[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {return size;}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {return arr;}
}