import repository.MedicineRepository;
import service.InventoryService;
import ui.PharmacyConsoleUI;

import java.nio.file.Path;
import java.nio.file.Files;

public class Main {
    
    public static void main(String[] args) {

        Path dataFile = Path.of("src", "medicines.txt");
        if (!Files.exists(dataFile)) {
            dataFile = Path.of("medicines.txt");
        }
        if (!Files.exists(dataFile)) {
            System.out.println("ERROR: medicines.txt was not found.");
            System.out.println("Keep it inside the src folder and run the app from the project folder or src folder.");
            return;
        }

        MedicineRepository repository = new MedicineRepository(dataFile);
        InventoryService inventory = new InventoryService(repository);
        PharmacyConsoleUI userInterface = new PharmacyConsoleUI(inventory);
        userInterface.start();
    }
}
