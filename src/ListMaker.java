import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {
    private static final Scanner in = new Scanner(System.in);
    private static final ArrayList<String> list = new ArrayList<>();

    public static void main(String[] args) {
        // Main menu loop
        boolean done = false;
        do {
            printList();               // numbered list every cycle
            printMenu();               // show menu every cycle

            String choice = SafeInput.getRegExString(in,
                    "Enter choice [A,D,I,P,Q]: ",
                    "[AaDdIiPpQq]");

            switch (choice.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();       // explicit print
                    pressEnterToContinue();
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(in, "Are you sure you want to quit")) {
                        done = true;
                    }
                    break;
            }
        } while (!done);

        System.out.println("\nGoodbye!");
    }

    // ---------- Menu helpers ----------
    private static void printMenu() {
        System.out.println("""
                ---------------- MENU ----------------
                [A] Add item to end
                [D] Delete item by number
                [I] Insert item at position
                [P] Print the list
                [Q] Quit (with confirmation)
                --------------------------------------""");
    }

    private static void printList() {
        System.out.println("\n=========== CURRENT LIST ===========");
        if (list.isEmpty()) {
            System.out.println("[empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%2d) %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("====================================\n");
    }

    private static void pressEnterToContinue() {
        System.out.print("Press <Enter> to continue...");
        in.nextLine();
    }

    // ---------- Operations ----------
    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add");
        list.add(item);
        System.out.println("Added to end.");
        pressEnterToContinue();
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            pressEnterToContinue();
            return;
        }
        int idx = getValidIndex("Enter item number to delete");
        String removed = list.remove(idx);
        System.out.printf("Deleted: \"%s\"%n", removed);
        pressEnterToContinue();
    }

    private static void insertItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert");
        // Allow inserting at end as well: valid positions are 1..(size+1)
        int pos = SafeInput.getRangedInt(in,
                "Enter position number to insert at (1.." + (list.size() + 1) + ")",
                1, list.size() + 1);
        list.add(pos - 1, item);
        System.out.printf("Inserted at position %d.%n", pos);
        pressEnterToContinue();
    }

    // ---------- Validation ----------
    private static int getValidIndex(String prompt) {
        // User sees 1-based numbers; convert to 0-based index internally
        int choice = SafeInput.getRangedInt(in,
                prompt + " (1.." + list.size() + ")", 1, list.size());
        return choice - 1;
    }
}