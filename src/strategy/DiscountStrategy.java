package strategy;

import model.DiscountResult;
import model.Order;

public interface DiscountStrategy {
    DiscountResult calculateDiscount(Order order);

    String getStrategyName();

    String getDescription();

    default boolean isApplicable(Order order) {
        return true;
    }
}