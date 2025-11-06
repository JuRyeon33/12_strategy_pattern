package model;

public class Customer {
    private String id;
    private String name;
    private String membershipLevel; // BRONZE, SILVER, GOLD, PLATINUM
    private int totalPurchases;
    private double totalSpent;
    private boolean isFirstTimeBuyer;

    public Customer(String id, String name, String membershipLevel) {
        this.id = id;
        this.name = name;
        this.membershipLevel = membershipLevel;
        this.totalPurchases = 0;
        this.totalSpent = 0.0;
        this.isFirstTimeBuyer = true;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getMembershipLevel() { return membershipLevel; }
    public int getTotalPurchases() { return totalPurchases; }
    public double getTotalSpent() { return totalSpent; }
    public boolean isFirstTimeBuyer() { return isFirstTimeBuyer; }

    public void addPurchase(double amount) {
        totalPurchases++;
        totalSpent += amount;
        isFirstTimeBuyer = false;
    }

    public void setMembershipLevel(String membershipLevel) {
        this.membershipLevel = membershipLevel;
    }

    @Override
    public String toString() {
        return String.format("%s (%s 등급)", name, membershipLevel);
    }
}