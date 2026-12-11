package service;

import model.Medicine;
import repository.MedicineRepository;
import util.ExpiryDateParser;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryService {
    private static final int LOW_STOCK_LIMIT = 100;

    private final MedicineRepository repository;
    private final ArrayList<Medicine> medicines;

    public InventoryService(MedicineRepository repository) {
        this.repository = repository;
        this.medicines = repository.load();
    }

    public List<Medicine> getAll() {
        return new ArrayList<>(medicines); 
    }

    public List<Medicine> search(String keyword) {
        String query = keyword.toLowerCase().trim();
        ArrayList<Medicine> matches = new ArrayList<>();
        for (Medicine medicine : medicines) {
            if (medicine.getName().toLowerCase().contains(query)
                    || medicine.getCompany().toLowerCase().contains(query)) {
                matches.add(medicine);
            }
        }
        return matches;
    }

    public List<Medicine> getLowStock() {
        ArrayList<Medicine> result = new ArrayList<>();
        for (Medicine medicine : medicines) {
            if (medicine.getStock() <= LOW_STOCK_LIMIT) result.add(medicine);
        }
        return result;
    }

    public List<Medicine> getExpiringSoon() {
        YearMonth currentMonth = YearMonth.now();
        YearMonth lastMonth = currentMonth.plusMonths(3);
        ArrayList<Medicine> result = new ArrayList<>();

        for (Medicine medicine : medicines) {
            YearMonth expiry = ExpiryDateParser.parse(medicine.getExpiry());
            if (expiry != null && !expiry.isBefore(currentMonth) && !expiry.isAfter(lastMonth)) {
                result.add(medicine);
            }
        }
        return result;
    }

    public List<Medicine> getExpired() {
        ArrayList<Medicine> result = new ArrayList<>();
        YearMonth currentMonth = YearMonth.now();
        for (Medicine medicine : medicines) {
            YearMonth expiry = ExpiryDateParser.parse(medicine.getExpiry());
            if (expiry != null && expiry.isBefore(currentMonth)) result.add(medicine);
        }
        return result;
    }

    public List<Medicine> getRandomShelfCheck() {
        ArrayList<Medicine> shuffled = new ArrayList<>(medicines);
        Collections.shuffle(shuffled);
        return new ArrayList<>(shuffled.subList(0, Math.min(3, shuffled.size())));
    }

    public Medicine findByName(String name) {
        for (Medicine medicine : medicines) {
            if (medicine.getName().equalsIgnoreCase(name.trim())) return medicine;
        }
        return null;
    }

    public boolean add(Medicine medicine) {
        if (findByName(medicine.getName()) != null) return false;
        medicines.add(medicine);
        save();
        return true;
    }

    public boolean update(String name, String company, int stock, String expiry,
                          int shelfRow, int shelfColumn, double price) {
        Medicine medicine = findByName(name);
        if (medicine == null) return false;
        medicine.setCompany(company);
        medicine.setStock(stock);
        medicine.setExpiry(expiry);
        medicine.setShelfRow(shelfRow);
        medicine.setShelfColumn(shelfColumn);
        medicine.setPrice(price);
        save();
        return true;
    }

    public boolean remove(String name) {
        Medicine medicine = findByName(name);
        if (medicine == null) return false;
        medicines.remove(medicine);
        save();
        return true;
    }

    public int removeExpired() {
        List<Medicine> expired = getExpired();
        medicines.removeAll(expired);
        if (!expired.isEmpty()) save();
        return expired.size();
    }

    public void save() {
        repository.save(medicines);
    }
}
