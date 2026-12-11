package model;

import java.util.Locale;

public class Medicine {
    private String name;
    private String company;
    private int stock;
    private String expiry;
    private int shelfRow;
    private int shelfColumn;
    private double price;

    public Medicine(String name, String company, int stock, String expiry,
                    int shelfRow, int shelfColumn, double price) {
        this.name = name;
        this.company = company;
        this.stock = stock;
        this.expiry = expiry;
        this.shelfRow = shelfRow;
        this.shelfColumn = shelfColumn;
        this.price = price;
    }

    public String getName() { return name; }
    
    public String getCompany() { return company; }
    
    public int getStock() { return stock; }
    
    public String getExpiry() { return expiry; }
    
    public int getShelfRow() { return shelfRow; }
    
    public int getShelfColumn() { return shelfColumn; }
    
    public double getPrice() { return price; }

    public void setCompany(String company) { this.company = company; }
    
    public void setStock(int stock) { this.stock = stock; }
    
    public void setExpiry(String expiry) { this.expiry = expiry; }
    
    public void setShelfRow(int shelfRow) { this.shelfRow = shelfRow; }
    
    public void setShelfColumn(int shelfColumn) { this.shelfColumn = shelfColumn; }
    
    public void setPrice(double price) { this.price = price; }

    public String toFileLine() {
        return name + "|" + company + "|" + stock + "|" + expiry + "|"
                + shelfRow + "|" + shelfColumn + "|" + String.format(Locale.US, "%.2f", price);
    }
}
