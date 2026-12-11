package ui;

import model.Medicine;
import service.InventoryService;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class PharmacyConsoleUI {
    private final InventoryService inventory;
    private final InputReader input;

    public PharmacyConsoleUI(InventoryService inventory) {
        this.inventory = inventory;
        this.input = new InputReader(new Scanner(System.in));
    }

    // Runs the main menu until the user exits.
    public void start() {
        while (true) {
            showTitle("SHELFX PHARMACY INVENTORY");
            System.out.println("1. View All Medicines");
            System.out.println("2. Find Medicine");
            System.out.println("3. Low Stock Medicines");
            System.out.println("4. Expiring Soon");
            System.out.println("5. Expired Medicines");
            System.out.println("6. Verify Shelf Location");
            System.out.println("7. Add Medicine");
            System.out.println("8. Update Medicine");
            System.out.println("9. Remove Medicine");
            System.out.println("0. Save and Exit\n");

            int choice = input.readInt("Choose an option: ", 0, 9);
            if (choice == 0) {
                inventory.save();
                System.out.println("Data saved. Goodbye!");
                return;
            }

            switch (choice) {
                case 1 -> viewAllMedicines();
                case 2 -> findMedicine();
                case 3 -> showLowStock();
                case 4 -> showExpiringSoon();
                case 5 -> showExpired();
                case 6 -> verifyShelfLocation();
                case 7 -> addMedicine();
                case 8 -> updateMedicine();
                case 9 -> removeMedicine();
                default -> System.out.println("Unknown option.");
            }
            input.waitForEnter();
        }
    }

    private void viewAllMedicines() {
        showTitle("ALL MEDICINES");
        showMedicineList(inventory.getAll());
    }

    private void findMedicine() {
        showTitle("FIND MEDICINE");
        String keyword = input.readText("Medicine name or company: ");
        showMedicineList(inventory.search(keyword));
    }

    private void showLowStock() {
        showTitle("LOW STOCK MEDICINES");
        showMedicineList(inventory.getLowStock());
    }

    private void showExpiringSoon() {
        showTitle("MEDICINES EXPIRING SOON");
        showMedicineList(inventory.getExpiringSoon());
    }

    private void showExpired() {
        showTitle("EXPIRED MEDICINES");
        List<Medicine> expired = inventory.getExpired();
        showMedicineList(expired);
        if (!expired.isEmpty() && input.readYesNo("Remove all expired medicines? (y/n): ")) {
            int removed = inventory.removeExpired();
            System.out.println(removed + " expired medicine(s) removed.");
        }
    }

    private void verifyShelfLocation() {
        showTitle("VERIFY SHELF LOCATION");
        List<Medicine> sample = inventory.getRandomShelfCheck();
        if (sample.isEmpty()) {
            System.out.println("There are no medicines to check.");
            return;
        }

        for (Medicine medicine : sample) {
            System.out.println("\nMedicine: " + medicine.getName());
            System.out.println("Expected Location: Row " + medicine.getShelfRow()
                    + ", Column " + medicine.getShelfColumn());
            if (input.readYesNo("Is it in the correct place? (y/n): ")) {
                System.out.println("Location confirmed!");
            } else {
                System.out.println("This medicine is misplaced.");
            }
        }
    }

    private void addMedicine() {
        showTitle("ADD A NEW MEDICINE");
        String name = input.readText("Medicine name: ");
        String company = input.readText("Company: ");
        int stock = input.readInt("Stock: ", 0, Integer.MAX_VALUE);
        String expiry = input.readExpiry();
        int row = input.readInt("Shelf row: ", 1, Integer.MAX_VALUE);
        int column = input.readInt("Shelf column: ", 1, Integer.MAX_VALUE);
        double price = input.readPrice();

        Medicine medicine = new Medicine(name, company, stock, expiry, row, column, price);
        if (inventory.add(medicine)) System.out.println("Medicine added!");
        else System.out.println("That medicine name is already in the inventory.");
    }

    private void updateMedicine() {
        showTitle("UPDATE MEDICINE");
        String name = input.readText("Medicine name to update: ");
        if (inventory.findByName(name) == null) {
            System.out.println("Medicine not found.");
            return;
        }

        String company = input.readText("New company: ");
        int stock = input.readInt("New stock: ", 0, Integer.MAX_VALUE);
        String expiry = input.readExpiry();
        int row = input.readInt("New shelf row: ", 1, Integer.MAX_VALUE);
        int column = input.readInt("New shelf column: ", 1, Integer.MAX_VALUE);
        double price = input.readPrice();

        inventory.update(name, company, stock, expiry, row, column, price);
        System.out.println("Medicine updated!");
    }

    private void removeMedicine() {
        showTitle("REMOVE MEDICINE");
        String name = input.readText("Medicine name to remove: ");
        Medicine medicine = inventory.findByName(name);
        if (medicine == null) {
            System.out.println("Medicine not found.");
            return;
        }

        if (input.readYesNo("Remove " + medicine.getName() + "? (y/n): ")) {
            inventory.remove(name);
            System.out.println("Medicine removed.");
        }
    }

    private void showMedicineList(List<Medicine> list) {
        if (list.isEmpty()) {
            System.out.println("\nNo medicines to show.");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            Medicine medicine = list.get(i);
            String[] details = {
                    " " + (i + 1) + ". " + medicine.getName(),
                    "     Company: " + medicine.getCompany(),
                    "     Stock: " + medicine.getStock() + "   Expiry: " + medicine.getExpiry(),
                    "     Shelf: Row " + medicine.getShelfRow() + ", Column " + medicine.getShelfColumn(),
                    String.format(Locale.US, "     Price: BDT %.2f", medicine.getPrice())
            };

            int width = 58;
            for (String detail : details) {
                if (detail.length() + 2 > width) {
                    width = detail.length() + 2;
                }
            }

            String border = "+" + "-".repeat(width) + "+";
            System.out.println("\n" + border);
            for (String detail : details) {
                System.out.printf("|%-" + width + "s|%n", detail);
            }
            System.out.println(border);
        }
    }

    private void showTitle(String title) {
        System.out.println("\n======================================================");
        System.out.println("  " + title);
        System.out.println("======================================================");
    }
}
