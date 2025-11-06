package strategy;

import model.DiscountResult;
import model.Order;

public class FixedAmountDiscountStrategy implements DiscountStrategy {
    private double discountAmount;
    private double minimumAmount;

    public FixedAmountDiscountStrategy(double discountAmount) {
        this(discountAmount, 0);
    }

    public FixedAmountDiscountStrategy(double discountAmount, double minimumAmount) {
        this.discountAmount = discountAmount;
        this.minimumAmount = minimumAmount;
    }

    @Override
    public DiscountResult calculateDiscount(Order order) {
        if (order.getSubtotal() < minimumAmount) {
            return new DiscountResult(order.getSubtotal(), 0,
                    getStrategyName(),
                    "최소 구매 금액 미달 (₩" + String.format("%,.0f", minimumAmount) + " 이상 구매 시 적용)");
        }

        // 할인 금액이 주문 금액을 초과하지 않도록 제한
        double actualDiscount = Math.min(discountAmount, order.getSubtotal());
        String description = String.format("₩%,.0f 할인", discountAmount);
        if (minimumAmount > 0) {
            description += String.format(" (₩%,.0f 이상 구매)", minimumAmount);
        }

        return new DiscountResult(order.getSubtotal(), actualDiscount,
                getStrategyName(), description);
    }

    @Override
    public String getStrategyName() {
        return "정액 할인";
    }

    @Override
    public String getDescription() {
        return String.format("₩%,.0f 할인", discountAmount);
    }
}