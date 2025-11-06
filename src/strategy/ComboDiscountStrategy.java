package strategy;

import model.DiscountResult;
import model.Order;

import java.util.ArrayList;
import java.util.List;

public class ComboDiscountStrategy implements DiscountStrategy {
    private List<DiscountStrategy> strategies;
    private CombinationMode mode;

    public enum CombinationMode {
        BEST_ONLY,    // 가장 좋은 할인만 적용
        STACKABLE,    // 모든 할인 누적 적용
        WEIGHTED      // 가중 평균으로 적용
    }

    public ComboDiscountStrategy(CombinationMode mode) {
        this.strategies = new ArrayList<>();
        this.mode = mode;
    }

    public ComboDiscountStrategy addStrategy(DiscountStrategy strategy) {
        strategies.add(strategy);
        return this;
    }

    @Override
    public DiscountResult calculateDiscount(Order order) {
        if (strategies.isEmpty()) {
            return new DiscountResult(order.getSubtotal(), 0, getStrategyName(), "적용 가능한 전략 없음");
        }

        List<DiscountResult> results = new ArrayList<>();
        for (DiscountStrategy strategy : strategies) {
            if (strategy.isApplicable(order)) {
                results.add(strategy.calculateDiscount(order));
            }
        }

        if (results.isEmpty()) {
            return new DiscountResult(order.getSubtotal(), 0, getStrategyName(), "적용 가능한 전략 없음");
        }

        return switch (mode) {
            case BEST_ONLY -> getBestDiscount(order.getSubtotal(), results);
            case STACKABLE -> getStackedDiscount(order.getSubtotal(), results);
            case WEIGHTED -> getWeightedDiscount(order.getSubtotal(), results);
        };
    }

    private DiscountResult getBestDiscount(double originalAmount, List<DiscountResult> results) {
        DiscountResult best = results.stream()
                .max((a, b) -> Double.compare(a.getDiscountAmount(), b.getDiscountAmount()))
                .orElse(new DiscountResult(originalAmount, 0, getStrategyName(), "할인 없음"));

        String description = "최고 할인 적용: " + best.getDescription();
        return new DiscountResult(originalAmount, best.getDiscountAmount(), getStrategyName(), description);
    }

    private DiscountResult getStackedDiscount(double originalAmount, List<DiscountResult> results) {
        double totalDiscount = results.stream()
                .mapToDouble(DiscountResult::getDiscountAmount)
                .sum();

        // 원금을 초과하는 할인 방지
        totalDiscount = Math.min(totalDiscount, originalAmount);

        StringBuilder description = new StringBuilder("누적 할인: ");
        for (int i = 0; i < results.size(); i++) {
            description.append(results.get(i).getStrategyName());
            if (i < results.size() - 1) description.append(" + ");
        }

        return new DiscountResult(originalAmount, totalDiscount, getStrategyName(), description.toString());
    }

    private DiscountResult getWeightedDiscount(double originalAmount, List<DiscountResult> results) {
        // 할인 금액의 평균으로 계산
        double averageDiscount = results.stream()
                .mapToDouble(DiscountResult::getDiscountAmount)
                .average()
                .orElse(0);

        String description = String.format("가중 평균 할인 (전략 %d개)", results.size());
        return new DiscountResult(originalAmount, averageDiscount, getStrategyName(), description);
    }

    @Override
    public String getStrategyName() {
        return "복합 할인";
    }

    @Override
    public String getDescription() {
        return String.format("복합 할인 (%s 모드, 전략 %d개)", mode, strategies.size());
    }
}