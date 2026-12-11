package repository;

import model.Medicine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MedicineRepository {
    private final Path filePath;

    public MedicineRepository(Path filePath) {
        this.filePath = filePath;
    }

    // Loads medicine records from the data file.
    public ArrayList<Medicine> load() {
        ArrayList<Medicine> medicines = new ArrayList<>();
        if (!Files.exists(filePath)) return medicines;

        try {
            List<String> lines = Files.readAllLines(filePath);
            int lineNumber = 0;

            for (String line : lines) {
                lineNumber++;
                String cleanLine = line.trim();
                if (cleanLine.isEmpty() || cleanLine.startsWith("#")) continue;

                try {
                    String[] parts = cleanLine.split("\\|", -1);
                    if (parts.length != 7) {
                        throw new IllegalArgumentException("Expected 7 fields");
                    }

                    Medicine medicine = new Medicine(
                            parts[0].trim(), parts[1].trim(), Integer.parseInt(parts[2].trim()),
                            parts[3].trim(), Integer.parseInt(parts[4].trim()),
                            Integer.parseInt(parts[5].trim()), Double.parseDouble(parts[6].trim())
                    );
                    medicines.add(medicine);
                } catch (RuntimeException badLine) {
                    System.out.println("Skipping invalid data on line " + lineNumber + ".");
                }
            }
        } catch (IOException problem) {
            System.out.println("Could not read " + filePath + ": " + problem.getMessage());
        }
        return medicines;
    }

    public void save(List<Medicine> medicines) {
        ArrayList<String> lines = new ArrayList<>();
        for (Medicine medicine : medicines) {
            lines.add(medicine.toFileLine()); 
        }

        try {
            Files.write(filePath, lines);
        } catch (IOException problem) {
            System.out.println("Could not save " + filePath + ": " + problem.getMessage());
        }
    }
}
