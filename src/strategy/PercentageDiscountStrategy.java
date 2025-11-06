package strategy;

import model.DiscountResult;
import model.Order;

public class PercentageDiscountStrategy implements DiscountStrategy {
    private double percentage;
    private double minimumAmount;

    public PercentageDiscountStrategy(double percentage) {
        this(percentage, 0);
    }

    public PercentageDiscountStrategy(double percentage, double minimumAmount) {
        this.percentage = percentage;
        this.minimumAmount = minimumAmount;
    }

    @Override
    public DiscountResult calculateDiscount(Order order) {
        if (order.getSubtotal() < minimumAmount) {
            return new DiscountResult(order.getSubtotal(), 0,
                    getStrategyName(),
                    "최소 구매 금액 미달 (₩" + String.format("%,.0f", minimumAmount) + " 이상 구매 시 적용)");
        }

        double discountAmount = order.getSubtotal() * (percentage / 100);
        String description = String.format("%.1f%% 할인", percentage);
        if (minimumAmount > 0) {
            description += String.format(" (₩%,.0f 이상 구매)", minimumAmount);
        }

        return new DiscountResult(order.getSubtotal(), discountAmount,
                getStrategyName(), description);
    }

    @Override
    public String getStrategyName() {
        return "퍼센트 할인";
    }

    @Override
    public String getDescription() {
        return String.format("%.1f%% 할인", percentage);
    }
}