package strategy;

import model.DiscountResult;
import model.Order;

public class BuyNGetMDiscountStrategy implements DiscountStrategy {
    private int buyQuantity;  // 구매해야 할 수량
    private int freeQuantity; // 무료로 받는 수량
    private String targetCategory; // 대상 카테고리 (null이면 전체)

    public BuyNGetMDiscountStrategy(int buyQuantity, int freeQuantity) {
        this(buyQuantity, freeQuantity, null);
    }

    public BuyNGetMDiscountStrategy(int buyQuantity, int freeQuantity, String targetCategory) {
        this.buyQuantity = buyQuantity;
        this.freeQuantity = freeQuantity;
        this.targetCategory = targetCategory;
    }

    @Override
    public DiscountResult calculateDiscount(Order order) {
        double totalDiscount = 0;
        int applicableItems = 0;

        for (Order.OrderItem item : order.getItems()) {
            if (targetCategory != null && !item.getProduct().getCategory().equalsIgnoreCase(targetCategory)) {
                continue; // 대상 카테고리가 아니면 스킵
            }

            int quantity = item.getQuantity();
            int freeItems = (quantity / (buyQuantity + freeQuantity)) * freeQuantity;

            if (freeItems > 0) {
                double itemDiscount = freeItems * item.getProduct().getPrice();
                totalDiscount += itemDiscount;
                applicableItems += freeItems;
            }
        }

        String description = String.format("%d+%d 할인", buyQuantity, freeQuantity);
        if (targetCategory != null) {
            description += String.format(" (%s 카테고리)", targetCategory);
        }
        if (applicableItems > 0) {
            description += String.format(" - %d개 무료", applicableItems);
        }

        return new DiscountResult(order.getSubtotal(), totalDiscount,
                getStrategyName(), description);
    }

    @Override
    public String getStrategyName() {
        return "묶음 할인";
    }

    @Override
    public String getDescription() {
        String desc = String.format("%d개 구매 시 %d개 무료", buyQuantity, freeQuantity);
        return targetCategory != null ? desc + " (" + targetCategory + ")" : desc;
    }
}