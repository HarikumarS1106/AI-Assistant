import java.util.Scanner;

// Controls the AI assistant and user interaction
public class Assistant {

    // Objects used by the Assistant class
    private MemoryManager memoryManager;
    private Scanner scanner;

    // Constructor
    public Assistant() {
        memoryManager = new MemoryManager();
        scanner = new Scanner(System.in);
    }

    // Starts the assistant
    public void start() {

        System.out.println("================================");
        System.out.println("   AI ASSISTANT WITH MEMORY");
        System.out.println("================================");

        while (true) {

            System.out.println("\n1. Add Memory");
            System.out.println("2. Show Memories");
            System.out.println("3. Search Memory");
            System.out.println("4. Exit");
            System.out.println("5. Clear All Memories");
            System.out.print("\nChoose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            // Menu selection using switch
            switch (choice) {

                case 1:
                    addMemory();
                    break;

                case 2:
                    memoryManager.showMemories();
                    break;

                case 3:
                    searchMemory();
                    break;

                case 4:
                    System.out.println("Assistant shutting down...");
                    return;

                case 5:
                    memoryManager.clearAllMemories();
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Adds a new memory
    private void addMemory() {

        System.out.print("Enter information: ");
        String information = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        memoryManager.addMemory(
                information,
                category
        );
    }

    // Searches existing memories
    private void searchMemory() {

        System.out.print("What do you want to remember? ");
        String keyword = scanner.nextLine();

        memoryManager.searchMemory(keyword);
    }
}