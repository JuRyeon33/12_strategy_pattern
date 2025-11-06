package strategy;

import model.Customer;
import model.DiscountResult;
import model.Order;

import java.util.List;

public class VipDiscountStrategy implements DiscountStrategy {
    private String requiredMembershipLevel;
    private double baseDiscountPercentage;
    private double loyaltyBonusPercentage; // 충성도 보너스

    public VipDiscountStrategy(String requiredMembershipLevel, double baseDiscountPercentage) {
        this(requiredMembershipLevel, baseDiscountPercentage, 0);
    }

    public VipDiscountStrategy(String requiredMembershipLevel, double baseDiscountPercentage,
                               double loyaltyBonusPercentage) {
        this.requiredMembershipLevel = requiredMembershipLevel;
        this.baseDiscountPercentage = baseDiscountPercentage;
        this.loyaltyBonusPercentage = loyaltyBonusPercentage;
    }

    @Override
    public boolean isApplicable(Order order) {
        return isEligibleMembership(order.getCustomer().getMembershipLevel());
    }

    @Override
    public DiscountResult calculateDiscount(Order order) {
        if (!isApplicable(order)) {
            return new DiscountResult(order.getSubtotal(), 0, getStrategyName(),
                    requiredMembershipLevel + " 등급 이상만 적용 가능");
        }

        Customer customer = order.getCustomer();
        double totalDiscountPercentage = baseDiscountPercentage;

        // 충성도 보너스 계산
        if (loyaltyBonusPercentage > 0 && customer.getTotalPurchases() >= 10) {
            totalDiscountPercentage += loyaltyBonusPercentage;
        }

        // 첫 구매 보너스
        if (customer.isFirstTimeBuyer()) {
            totalDiscountPercentage += 5; // 첫 구매 고객 5% 추가 할인
        }

        double discountAmount = order.getSubtotal() * (totalDiscountPercentage / 100);

        String description = String.format("%s 등급 %.1f%% 할인",
                customer.getMembershipLevel(), totalDiscountPercentage);
        if (customer.getTotalPurchases() >= 10) {
            description += " (충성도 보너스 포함)";
        }
        if (customer.isFirstTimeBuyer()) {
            description += " (첫 구매 보너스 포함)";
        }

        return new DiscountResult(order.getSubtotal(), discountAmount, getStrategyName(), description);
    }

    private boolean isEligibleMembership(String customerLevel) {
        List<String> levels = List.of("BRONZE", "SILVER", "GOLD", "PLATINUM");
        int customerIndex = levels.indexOf(customerLevel);
        int requiredIndex = levels.indexOf(requiredMembershipLevel);
        return customerIndex >= requiredIndex;
    }

    @Override
    public String getStrategyName() {
        return "VIP 할인";
    }

    @Override
    public String getDescription() {
        return String.format("%s 등급 이상 %.1f%% 할인", requiredMembershipLevel, baseDiscountPercentage);
    }
}