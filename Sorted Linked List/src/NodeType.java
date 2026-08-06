
/**
 * Represents a node in the linked list.
 * Contains both data (ItemType) and reference to next node.
 */
public class NodeType {
    // Stores the actual data for this node (made public as per requirements)
    public ItemType info;
    // Reference to the next node in the list (null if last node)
    public NodeType next;

    /**
     * Creates a new node with given item.
     * Initializes next reference to null.
     * @param item The ItemType to store in this node
     */
    public NodeType(ItemType item) {
        // Store the provided item in this node
        this.info = item;
        // Initialize next reference to null (no next node yet)
        this.next = null;
    }
}
