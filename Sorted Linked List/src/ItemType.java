

/**
 * Represents an item in the sorted linked list.
 * Maintains a single integer value and provides comparison functionality.
  */
public class ItemType {
    // Stores the integer value for this item - made private for encapsulation
    private int value;

    /**
     * Initializes a new item with the given value.
     * Required by assignment instead of constructor.
     * @param num Integer value to store in this item
     */
    public void initialize(int num) {
        // Set the internal value field to the provided number
        this.value = num;
    }

    /**
     * Compares this item with another item for sorting.
     * Required for maintaining sorted order in the list.
     * @param item The item to compare this one with
     * @return -1 if this value is less, 0 if equal, 1 if greater
     */
    public int compareTo(ItemType item) {
        // Check if this value is less than the parameter's value
        if (this.value < item.getValue()) {
            // Return -1 to indicate this item should come before parameter
            return -1;
        }
        // Check if this value is greater than the parameter's value
        if (this.value > item.getValue()) {
            // Return 1 to indicate this item should come after parameter
            return 1;
        }
        // Values must be equal if we reach here
        return 0;
    }

    /**
     * Gets the stored integer value.
     * Provides read access to private value field.
     * @return The integer value stored in this item
     */
    public int getValue() {
        // Return the internally stored value
        return value;
    }
}
