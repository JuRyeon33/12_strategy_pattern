package model;

public class DiscountResult {
    private double originalAmount;
    private double discountAmount;
    private double finalAmount;
    private String strategyName;
    private String description;

    public DiscountResult(double originalAmount, double discountAmount,
                          String strategyName, String description) {
        this.originalAmount = originalAmount;
        this.discountAmount = discountAmount;
        this.finalAmount = originalAmount - discountAmount;
        this.strategyName = strategyName;
        this.description = description;
    }

    public double getOriginalAmount() { return originalAmount; }
    public double getDiscountAmount() { return discountAmount; }
    public double getFinalAmount() { return finalAmount; }
    public String getStrategyName() { return strategyName; }
    public String getDescription() { return description; }
    public double getDiscountPercentage() {
        return originalAmount > 0 ? (discountAmount / originalAmount) * 100 : 0;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s\n원가: ₩%,.0f → 할인: ₩%,.0f (%.1f%%) → 최종: ₩%,.0f",
                strategyName, description, originalAmount, discountAmount,
                getDiscountPercentage(), finalAmount);
    }
}