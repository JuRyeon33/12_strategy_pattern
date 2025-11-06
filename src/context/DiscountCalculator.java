package context;

import model.DiscountResult;
import model.Order;
import strategy.DiscountStrategy;

import java.util.ArrayList;
import java.util.List;

public class DiscountCalculator {
    private DiscountStrategy currentStrategy;
    private List<DiscountResult> calculationHistory;

    public DiscountCalculator() {
        this.calculationHistory = new ArrayList<>();
    }

    public DiscountCalculator(DiscountStrategy strategy) {
        this();
        this.currentStrategy = strategy;
    }

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.currentStrategy = strategy;
        System.out.println("할인 전략 변경: " + strategy.getStrategyName());
    }

    public DiscountResult calculateDiscount(Order order) {
        if (currentStrategy == null) {
            throw new IllegalStateException("할인 전략이 설정되지 않았습니다.");
        }

        DiscountResult result = currentStrategy.calculateDiscount(order);
        calculationHistory.add(result);

        order.setDiscountAmount(result.getDiscountAmount());
        order.setFinalAmount(result.getFinalAmount());

        return result;
    }

    public List<DiscountResult> getCalculationHistory() {
        return new ArrayList<>(calculationHistory);
    }

    public void clearHistory() {
        calculationHistory.clear();
    }

    public void compareStrategies(Order order, List<DiscountStrategy> strategies) {
        System.out.println("=== 할인 전략 비교 ===");
        System.out.println("주문: " + order);
        System.out.println();

        DiscountStrategy originalStrategy = currentStrategy;

        for (DiscountStrategy strategy: strategies) {
            setDiscountStrategy(strategy);
            DiscountResult result = calculateDiscount(order);
            System.out.println(result);
            System.out.println();
        }

        if (originalStrategy != null) {
            setDiscountStrategy(originalStrategy);
        }
    }

    public DiscountStrategy getCurrentStrategy() {
        return currentStrategy;
    }
}