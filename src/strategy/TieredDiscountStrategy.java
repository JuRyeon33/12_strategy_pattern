package strategy;

import model.DiscountResult;
import model.Order;

import java.util.ArrayList;
import java.util.List;

public class TieredDiscountStrategy implements DiscountStrategy {
    private List<DiscountTier> tiers;

    public TieredDiscountStrategy() {
        this.tiers = new ArrayList<>();
    }

    public TieredDiscountStrategy addTier(double minAmount, double discountPercentage) {
        tiers.add(new DiscountTier(minAmount, discountPercentage));
        // 최소 금액 기준으로 내림차순 정렬
        tiers.sort((a, b) -> Double.compare(b.minAmount, a.minAmount));
        return this;
    }

    @Override
    public DiscountResult calculateDiscount(Order order) {
        double amount = order.getSubtotal();
        DiscountTier applicableTier = null;

        // 적용 가능한 최고 등급 찾기
        for (DiscountTier tier : tiers) {
            if (amount >= tier.minAmount) {
                applicableTier = tier;
                break;
            }
        }

        if (applicableTier == null) {
            return new DiscountResult(amount, 0, getStrategyName(), "적용 가능한 할인 등급 없음");
        }

        double discountAmount = amount * (applicableTier.discountPercentage / 100);
        String description = String.format("₩%,.0f 이상 구매로 %.1f%% 할인 적용",
                applicableTier.minAmount, applicableTier.discountPercentage);

        return new DiscountResult(amount, discountAmount, getStrategyName(), description);
    }

    @Override
    public String getStrategyName() {
        return "구매금액별 차등할인";
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder("구매 금액별 차등 할인: ");
        for (int i = tiers.size() - 1; i >= 0; i--) {
            DiscountTier tier = tiers.get(i);
            sb.append(String.format("₩%,.0f 이상 %.1f%%", tier.minAmount, tier.discountPercentage));
            if (i > 0) sb.append(", ");
        }
        return sb.toString();
    }

    // 할인 등급 내부 클래스
    private static class DiscountTier {
        double minAmount;
        double discountPercentage;

        DiscountTier(double minAmount, double discountPercentage) {
            this.minAmount = minAmount;
            this.discountPercentage = discountPercentage;
        }
    }
}