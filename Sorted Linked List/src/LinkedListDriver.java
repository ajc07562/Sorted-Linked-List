
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Driver program for sorted linked list implementation.
 * Provides command line interface for list operations.
 */
public class LinkedListDriver {

    /**
     * Main method implementing command line interface.
     * @param args Command line arguments (expects input file path)
     */
    public static void main(String[] args) {
        // Check if correct number of arguments provided
        if (args.length != 1) {
            // Print usage message
            System.out.println("Usage: java LinkedListDriver <input-file>");
            // Exit program
            return;
        }

        // Create new sorted linked list
        SortedLinkedList list = new SortedLinkedList();
        // Initialize file scanner
        Scanner fileScanner = null;

        try {
            // Open input file
            fileScanner = new Scanner(new File(args[0]));
            // Read all integers from file
            while (fileScanner.hasNextInt()) {
                // Create new item for each number
                ItemType item = new ItemType();
                item.initialize(fileScanner.nextInt());
                // Insert into list
                list.insertItem(item);
            }
        } catch (FileNotFoundException e) {
            // Handle file not found error
            System.out.println("Error: Unable to open input file " + args[0]);
            return;
        } catch (InputMismatchException e) {
            // Handle invalid data error
            System.out.println("Error: Invalid data in input file");
            return;
        } finally {
            // Close file scanner if opened
            if (fileScanner != null) {
                fileScanner.close();
            }
        }

        // Create scanner for user input
        Scanner scanner = new Scanner(System.in);
        // Display available commands
        printCommands();

        System.out.print("Enter a command: ");
        // Main command loop
        while (true) {
            // Prompt for command

             String command = scanner.nextLine().trim().toLowerCase();

            // Read and process command
             // String command = scanner.nextLine().trim().toLowerCase();

            try {
                // boolean validCommand = false;
                // Process command
                switch (command) {
                case "i":  // Insert
                    // Prompt for number
                    System.out.print("Enter a number to insert: ");
                    // Read and parse input
                    int num = Integer.parseInt(scanner.nextLine());
                    System.out.println("Original list: " + list.printList());
                    // Create new item
                    ItemType insertItem = new ItemType();
                    insertItem.initialize(num);
                    // Insert into list
                    list.insertItem(insertItem);
                    System.out.println("New list: " + list.printList());


                    break;

                case "d":  // Delete
                    // Prompt for number
                    System.out.print("Enter a number to delete: ");
                    // Read and parse input
                    num = Integer.parseInt(scanner.nextLine());
                    // Create item to delete
                    ItemType deleteItem = new ItemType();
                    deleteItem.initialize(num);
                    // Delete from list
                    list.deleteItem(deleteItem);

                    break;

                case "s":  // Search
                    // Prompt for number
                    System.out.print("Enter a number to search: ");
                    // Read and parse input
                    num = Integer.parseInt(scanner.nextLine());
                    // Create item to search
                    ItemType searchItem = new ItemType();
                    searchItem.initialize(num);
                    // Search list
                    list.searchItem(searchItem);

                    break;

                case "n":  // Next item
                    // Get next item from iterator
                    ItemType nextItem = list.getNextItem();
                    // Print if item exists
                    if (nextItem != null) {
                        System.out.println(nextItem.getValue());
                    }

                    break;

                case "r":  // Reset iterator
                    // Reset list iterator
                    list.resetList();
                    System.out.println("Iterator is reset");
                    break;

                case "a":  // Delete alternate
                    // Delete alternate nodes
                    list.deleteAlternateNodes();

                    break;

                case "m":  // Merge
                    // Prompt for list length
                    System.out.print("Enter length of new list: ");
                    // Read and parse length
                    int length = Integer.parseInt(scanner.nextLine());
                    // Prompt for numbers
                    System.out.print("Enter the numbers: ");
                    // Split input into array
                    //String[] numbers = scanner.next
                    // Split input into array of numbers
                    String[] numbers = scanner.nextLine().trim().split("\\s+");
                    // Verify correct number of inputs
                    if (numbers.length != length) {
                        // Print error message
                        System.out.println("Error: Incorrect number of items");
                        break;
                    }

                    // Create new list for merging
                    SortedLinkedList newList = new SortedLinkedList();
                    // Process each input number
                    for (String numStr : numbers) {
                        // Create new item
                        ItemType item = new ItemType();
                        // Parse and initialize item
                        item.initialize(Integer.parseInt(numStr));
                        // Add to new list
                        newList.insertItem(item);
                    }

                        // Print both lists
                    System.out.println("The list 1: " + list.printList());
                    System.out.println("The list 2: " + newList.printList());
                    // Perform merge operation
                    //      list.mergeList(newList);

                    SortedLinkedList mergedList = list.mergeList(newList);
                    System.out.println("Merged list: " + mergedList.printList());


                    break;

                case "t":  // Intersection
                    // Prompt for list length
                    System.out.print("Enter length of new list: ");
                    // Read and parse length
                    length = Integer.parseInt(scanner.nextLine());
                    // Prompt for numbers
                    System.out.print("Enter the numbers: ");
                    // Split input into array
                    numbers = scanner.nextLine().trim().split("\\s+");
                    // Verify correct number of inputs
                    if (numbers.length != length) {
                        // Print error message
                        System.out.println("Error: Incorrect number of items");
                        break;
                    }

                    // Create new list for intersection
                    newList = new SortedLinkedList();
                    // Process each input number
                    for (String numStr : numbers) {
                        // Create new item
                        ItemType item = new ItemType();
                        // Parse and initialize item
                        item.initialize(Integer.parseInt(numStr));
                        // Add to new list
                        newList.insertItem(item);
                    }

                    // Print both lists
                    System.out.println("The list 1: " + list.printList());
                    System.out.println("The list 2: " + newList.printList());
                    // Find intersection
                    SortedLinkedList intersection = list.intersection(newList);
                    // Print result
                    System.out.println("Intersection of lists: " + intersection.printList());


                    break;

                case "p":  // Print
                    // Print current list state
                    System.out.println("Original list: " + list.printList());
                    list.resetList();

                    break;

                case "l":  // Length
                    // Print list length
                    System.out.println("The length of the list is " + list.getLength());
                    break;

                case "q":  // Quit
                    // Print exit message
                    System.out.println("Exiting the program...");
                    // Close scanner
                    scanner.close();
                    // Exit program


                    return;

                default:  // Invalid command
                    // Print error message
                    System.out.print("Invalid command, try again: ");

                    //             break;

                    continue;
                }


                if (command.equals("p") || command.equals("t") || command.equals("m") ||
                command.equals("a") || command.equals("l") || command.equals("r") ||
                command.equals("n") || command.equals("s") || command.equals("d") ||
                command.equals("i")) {

                    System.out.print("Enter a command: ");
                }


            } catch (NumberFormatException e) {
                // Handle invalid number input
                System.out.println("Error: Please enter a valid number");
            } catch (Exception e) {
                // Handle any other unexpected errors
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }

    /**
     * Prints the list of available commands.
     */
    private static void printCommands() {
        // Print header
        System.out.println("Commands:");
        // Print each command with description
        System.out.println("(i) - Insert value");
        System.out.println("(d) - Delete value");
        System.out.println("(s) - Search value");
        System.out.println("(n) - Print next iterator value");
        System.out.println("(r) - Reset iterator");
        System.out.println("(a) - Delete alternate nodes");
        System.out.println("(m) - Merge lists");
        System.out.println("(t) - Find intersection");
        System.out.println("(p) - Print list");
        System.out.println("(l) - Print length");
        System.out.println("(q) - Quit program");
    }
}
