package factory;

import strategy.*;

public class DiscountStrategyFactory {

    public static DiscountStrategy createPercentageDiscount(double percentage) {
        return new PercentageDiscountStrategy(percentage);
    }

    public static DiscountStrategy createPercentageDiscount(double percentage, double minimumAmount) {
        return new PercentageDiscountStrategy(percentage, minimumAmount);
    }

    public static DiscountStrategy createFixedAmountDiscount(double amount) {
        return new FixedAmountDiscountStrategy(amount);
    }

    public static DiscountStrategy createFixedAmountDiscount(double amount, double minimumAmount) {
        return new FixedAmountDiscountStrategy(amount, minimumAmount);
    }

    public static DiscountStrategy createBuyNGetMDiscount(int buyN, int getM) {
        return new BuyNGetMDiscountStrategy(buyN, getM);
    }

    public static DiscountStrategy createBuyNGetMDiscount(int buyN, int getM, String category) {
        return new BuyNGetMDiscountStrategy(buyN, getM, category);
    }

    public static DiscountStrategy createTieredDiscount() {
        return new TieredDiscountStrategy()
                .addTier(100000, 5)   // 10만원 이상 5%
                .addTier(300000, 10)  // 30만원 이상 10%
                .addTier(500000, 15)  // 50만원 이상 15%
                .addTier(1000000, 20); // 100만원 이상 20%
    }

    public static DiscountStrategy createVipDiscount(String membershipLevel, double percentage) {
        return new VipDiscountStrategy(membershipLevel, percentage);
    }

    public static DiscountStrategy createVipDiscount(String membershipLevel, double percentage, double loyaltyBonus) {
        return new VipDiscountStrategy(membershipLevel, percentage, loyaltyBonus);
    }

    public static DiscountStrategy createComboStrategy(ComboDiscountStrategy.CombinationMode mode) {
        return new ComboDiscountStrategy(mode);
    }

    // 미리 정의된 전략들
    public static class Presets {
        public static DiscountStrategy newCustomer() {
            return createPercentageDiscount(10, 50000); // 5만원 이상 10% 할인
        }

        public static DiscountStrategy weekendSpecial() {
            return createFixedAmountDiscount(20000, 100000); // 10만원 이상 2만원 할인
        }

        public static DiscountStrategy flashSale() {
            return createPercentageDiscount(30); // 30% 할인
        }

        public static DiscountStrategy bookCategory2Plus1() {
            return createBuyNGetMDiscount(2, 1, "도서"); // 도서 2+1 이벤트
        }

        public static DiscountStrategy goldMemberSpecial() {
            return createVipDiscount("GOLD", 15, 5); // 골드 멤버 15% + 충성도 5%
        }

        public static DiscountStrategy bestDeal() {
            return new ComboDiscountStrategy(ComboDiscountStrategy.CombinationMode.BEST_ONLY)
                    .addStrategy(newCustomer())
                    .addStrategy(createTieredDiscount())
                    .addStrategy(goldMemberSpecial());
        }
    }
}