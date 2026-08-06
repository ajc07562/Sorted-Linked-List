
/**
 * Implements a sorted singly-linked list.
 * Maintains items in ascending order with no duplicates.
 */
public class SortedLinkedList {
    // Reference to first node in the list (null if empty)
    private NodeType head;
    // Reference to current position for iterator functionality
    private NodeType currentPos;

    /**
     * Creates a new empty sorted linked list.
     * Initializes head and iterator position to null.
     */
    public SortedLinkedList() {
        // Initialize head to null - empty list
        head = null;
        // Initialize iterator position to null - not iterating
        currentPos = null;
    }

    /**
     * Gets the current length of the list.
     * Counts nodes by traversing the entire list.
     * @return Number of nodes in the list
     */
    public int getLength() {
        // Initialize counter for number of nodes
        int count = 0;
        // Start at the first node
        NodeType current = head;
        // Loop until we reach the end of the list
        while (current != null) {
            // Increment the counter for each node
            count++;
            // Move to the next node
            current = current.next;
        }
        // Return the final count
        return count;
    }

    /**
     * Inserts an item into the list maintaining sorted order.
     * Handles duplicates and maintains ascending order.
     * @param item The item to insert into the list
     */
    public void insertItem(ItemType item) {

        // Create a new node to hold the item
        NodeType newNode = new NodeType(item);

        // Handle empty list case
        if (head == null) {
            // Set the new node as the head
            head = newNode;

            // Exit the method
            return;
        }

        // Check for duplicates by traversing the list
        NodeType current = head;
        while (current != null) {
            // Compare current node's value with new item
            if (current.info.compareTo(item) == 0) {
                // Print duplicate error message
                System.out.println("Item already exists");

                // Exit the method
                return;
            }
            // Move to next node
            current = current.next;
        }

        // Check if new item should be inserted at the beginning
        if (head.info.compareTo(item) > 0) {
            // Set new node's next to current head
            newNode.next = head;
            // Update head to new node
            head = newNode;

            // Exit the method
            return;
        }

        // Find insertion point in the middle or end
        current = head;
        // Continue while we haven't reached the end and current node is smaller
        while (current.next != null && current.next.info.compareTo(item) < 0) {
            // Move to next node
            current = current.next;
        }

        // Insert the new node
        newNode.next = current.next;  // Set new node's next pointer
        current.next = newNode;       // Update current node's next pointer
        // Print the final updated list

    }

    /**
     * Deletes specified item from the list if found.
     * Handles all edge cases including empty list.
     * @param item The item to delete
     */
    public void deleteItem(ItemType item) {
        // Print original list state
        System.out.println("Original list : " + this.printList());

        // Check if list is empty
        if (head == null) {
            // Print empty list error message
            System.out.println("You cannot delete from an empty list");
            // Exit the method
            return;
        }

        // Check if first item should be deleted
        if (head.info.compareTo(item) == 0) {
            // Update head to skip first node
            head = head.next;
            // Print updated list
            System.out.println("New list : " + this.printList());
            // Exit the method
            return;
        }

        // Search for item to delete
        NodeType current = head;
        // Continue while there are more nodes to check
        while (current.next != null) {
            // Check if next node should be deleted
            if (current.next.info.compareTo(item) == 0) {
                // Update pointer to skip the next node
                current.next = current.next.next;
                // Print updated list
                System.out.println("New list : " + this.printList());
                // Exit the method
                return;
            }
            // Move to next node
            current = current.next;
        }

        // Item wasn't found in the list
        System.out.println("The item is not present in the list");
        // Print unchanged list
        System.out.println("New list : " + this.printList());
    }

    /**
     * Searches for an item in the list.
     * @param item The item to search for
     * @return Position of item (1-based) or -1 if not found
     */
    public int searchItem(ItemType item) {
        // Print current list state
        System.out.println("Original list : " + this.printList());

        // Check if list is empty
        if (head == null) {
            // Print empty list message
            System.out.println("The list is empty");
            // Return -1 to indicate item not found
            return -1;
        }

        // Initialize variables for search
        NodeType current = head;  // Start at first node
        int position = 1;         // Position counter (1-based)

        // Search through the list
        while (current != null) {
            // Check if current node contains target item
            if (current.info.compareTo(item) == 0) {
                // Print success message with position
                System.out.println("The item is present at index " + position);
                // Return the position
                return position;
            }
            // Move to next node
            current = current.next;
            // Increment position counter
            position++;
        }

        // Item wasn't found
        System.out.println("Item is not present in the list");
        // Return -1 to indicate not found
        return -1;
    }

    /**
     * Gets next item using iterator.
     * @return Next item or null if at end
     */
    public ItemType getNextItem() {
        // Check if list is empty
        if (head == null) {
            // Print empty list message
            System.out.println("The list is empty");
            // Return null as there are no items
            return null;
        }

        // Check if iteration not started
        if (currentPos == null) {
            // Start iteration at head
            currentPos = head;
            // Return first item
            return currentPos.info;
        }

        // Check if at end of list
        if (currentPos.next == null) {
            // Print end of list message

            System.out.println("End of the list has been reached");
            // Reset iterator
            currentPos = null;
            // Return null to indicate end
            //return currentPos.info;
            return null;
        }

        // Move to next position
        currentPos = currentPos.next;
        // Return item at new position
        return currentPos.info;
    }

    /**
     * Resets the iterator to start of list.
     */
    public void resetList() {
        // Reset current position to null
        currentPos = null;
        // Print confirmation message
        //        System.out.println("Iterator is reset");
    }

    /**
     * Deletes alternate nodes starting from second node.
     */
    public void deleteAlternateNodes() {
        // Print original list state
        System.out.println("Original list: " + this.printList());

        // Check if list is empty
        if (head == null) {
            // Print empty list message
            System.out.println("The list is empty");
            System.out.println("Modified list:");
            // Exit the method
            return;
        }

        if (head != null && head.next == null) {

            System.out.println("Modified list: " + this.printList());
            head = null;
            return;
        }


        if (head.next == null) {
            System.out.println("Modified list: " + this.printList());
            return;
        }


        // Start at first node
        NodeType current = head;
        // Continue while current and next node exist
        while (current != null && current.next != null) {
            // Skip the next node by updating pointer
            current.next = current.next.next;
            // Move to the next position (two nodes ahead)
            current = current.next;
        }


        // Print final state of list
        System.out.println("Modified list: " + this.printList());

    }

    /**
     * Merges another list into this one.
     * @param other The list to merge with
     * @return merged list
     */
    public SortedLinkedList mergeList(SortedLinkedList other) {

        SortedLinkedList result = new SortedLinkedList();
        // Start at beginning of other list
        NodeType current = this.head;
        // Process each node in other list
        while (current != null) {
            // Create new item with same value
            ItemType newItem = new ItemType();
            newItem.initialize(current.info.getValue());
            // Insert item into this list
            result.insertItem(newItem);
            // Move to next node in other list
            current = current.next;
        }


        current = other.head;
        while (current != null) {
            ItemType newItem = new ItemType();
            newItem.initialize(current.info.getValue());
            result.insertItem(newItem);



            current = current.next;
        }

        // Return the merged list
        return result;
    }

    /**
     * Creates intersection with another list.
     * @param other The list to intersect with
     * @return New list with common elements
     */
    public SortedLinkedList intersection(SortedLinkedList other) {
        // Create new list for result
        SortedLinkedList result = new SortedLinkedList();
        // Start at beginning of this list
        NodeType current = head;

        // Check each item in this list
        while (current != null) {
            // Start at beginning of other list
            NodeType otherCurrent = other.head;
            // Check each item in other list
            while (otherCurrent != null) {
                // Compare items from both lists
                if (current.info.compareTo(otherCurrent.info) == 0) {
                    // Create new item for matching value
                    ItemType newItem = new ItemType();
                    newItem.initialize(current.info.getValue());
                    // Add to result list
                    result.insertItem(newItem);
                    // Stop checking other list
                    break;
                }
                // Move to next item in other list
                otherCurrent = otherCurrent.next;
            }
            // Move to next item in this list
            current = current.next;
        }

        // Return the intersection list
        return result;
    }

    /**
     * Creates string representation of list.
     * @return Space-separated string of values
     */
    public String printList() {
        // Check for empty list
        if (head == null) {
            return "";
        }

        // Create string builder for result
        StringBuilder result = new StringBuilder();
        // Start at first node
        NodeType current = head;

        // Process each node
        while (current != null) {
            // Add current value and space
            result.append(current.info.getValue()).append(" ");
            // Move to next node
            current = current.next;
        }

        // Remove trailing space and return
        return result.toString().trim();
    }

}
