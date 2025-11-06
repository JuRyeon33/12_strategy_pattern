import context.DiscountCalculator;
import context.ShoppingCart;
import factory.DiscountStrategyFactory;
import model.Customer;
import model.DiscountResult;
import model.Order;
import model.Product;
import strategy.DiscountStrategy;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("🛒 이커머스 할인 정책 시스템 데모\n");

//        demonstrateBasicStrategies();

//        demonstrateAdvancedStrategies();

//        demonstrateCustomerSpecificDiscounts();

        demonstrateStrategyComparison();
    }

    private static void demonstrateBasicStrategies() {
        System.out.println("=== 1. 기본 할인 전략 데모 ===");

        Product laptop = new Product("P001", "노트북", 1200000, "전자제품", "삼성");
        Product mouse = new Product("P002", "무선마우스", 50000, "전자제품", "로지텍");

        Customer regularCustomer = new Customer("C001", "김철수", "BRONZE");

        ShoppingCart cart = new ShoppingCart("CART001", regularCustomer);
        cart.addProduct(laptop, 1);
        cart.addProduct(mouse, 2);
        cart.showCart();

        DiscountStrategy percentDiscount = DiscountStrategyFactory.createPercentageDiscount(10);
        DiscountResult result1 = cart.applyDiscountStrategy(percentDiscount);
        System.out.println(result1);
        System.out.println();

        DiscountStrategy fixedDiscount = DiscountStrategyFactory.createFixedAmountDiscount(100000);
        DiscountResult result2 = cart.applyDiscountStrategy(fixedDiscount);
        System.out.println(result2);
        System.out.println();

        System.out.println("=".repeat(60) + "\n");
    }

    private static void demonstrateAdvancedStrategies() {
        System.out.println("=== 2. 고급 할인 전략 데모 ===");

        // 상품 준비
        Product book1 = new Product("B001", "자바 프로그래밍", 30000, "도서", "한빛미디어");
        Product book2 = new Product("B002", "스프링 부트", 35000, "도서", "한빛미디어");
        Product book3 = new Product("B003", "알고리즘 문제해결", 40000, "도서", "종합출판사");

        Customer bookLover = new Customer("C002", "이영희", "SILVER");
        ShoppingCart bookCart = new ShoppingCart("CART002", bookLover);

        bookCart.addProduct(book1, 3);
        bookCart.addProduct(book2, 2);
        bookCart.addProduct(book3, 1);
        bookCart.showCart();

        // 2+1 이벤트 (도서 카테고리)
        DiscountStrategy buyTwoGetOne = DiscountStrategyFactory.createBuyNGetMDiscount(2, 1, "도서");
        DiscountResult result1 = bookCart.applyDiscountStrategy(buyTwoGetOne);
        System.out.println(result1);
        System.out.println();

        // 구매금액별 차등할인
        DiscountStrategy tieredDiscount = DiscountStrategyFactory.createTieredDiscount();
        DiscountResult result2 = bookCart.applyDiscountStrategy(tieredDiscount);
        System.out.println(result2);
        System.out.println();

        System.out.println("=".repeat(60) + "\n");
    }

    private static void demonstrateCustomerSpecificDiscounts() {
        System.out.println("=== 3. 고객별 맞춤 할인 데모 ===");

        // 다양한 등급의 고객들
        Customer bronze = new Customer("C003", "박민수", "BRONZE");
        Customer gold = new Customer("C004", "최지영", "GOLD");
        gold.addPurchase(500000); // 기존 구매 이력

        Customer platinum = new Customer("C005", "정상훈", "PLATINUM");
        platinum.addPurchase(2000000); // 많은 구매 이력
        for (int i = 0; i < 15; i++) {
            platinum.addPurchase(100000); // 충성 고객
        }

        // 상품 준비
        Product smartphone = new Product("P003", "스마트폰", 800000, "전자제품", "애플");

        // 각 고객별로 VIP 할인 적용
        List<Customer> customers = List.of(bronze, gold, platinum);
        DiscountStrategy vipDiscount = DiscountStrategyFactory.createVipDiscount("GOLD", 12, 3);

        for (Customer customer : customers) {
            ShoppingCart cart = new ShoppingCart("CART-" + customer.getId(), customer);
            cart.addProduct(smartphone, 1);

            System.out.println("고객: " + customer);
            DiscountResult result = cart.applyDiscountStrategy(vipDiscount);
            System.out.println(result);
            System.out.println();
        }

        System.out.println("=".repeat(60) + "\n");
    }

    private static void demonstrateDynamicStrategyChange() {
        System.out.println("=== 4. 실시간 전략 교체 데모 ===");

        Product tablet = new Product("P004", "태블릿", 600000, "전자제품", "삼성");
        Product keyboard = new Product("P005", "기계식키보드", 150000, "전자제품", "체리");

        Customer customer = new Customer("C006", "윤서진", "GOLD");
        ShoppingCart cart = new ShoppingCart("CART006", customer);
        cart.addProduct(tablet, 1);
        cart.addProduct(keyboard, 1);

        cart.showCart();

        DiscountCalculator calculator = cart.getDiscountCalculator();
        Order order = cart.createOrder();

        // 전략 1: 일반 퍼센트 할인
        System.out.println(">>> 전략 1: 일반 퍼센트 할인");
        calculator.setDiscountStrategy(DiscountStrategyFactory.createPercentageDiscount(8));
        DiscountResult result1 = calculator.calculateDiscount(order);
        System.out.println(result1);
        System.out.println();

        // 전략 2: 타임 세일 (정액 할인)
        System.out.println(">>> 전략 2: 타임 세일 전환");
        calculator.setDiscountStrategy(DiscountStrategyFactory.createFixedAmountDiscount(80000));
        DiscountResult result2 = calculator.calculateDiscount(order);
        System.out.println(result2);
        System.out.println();

        // 전략 3: VIP 전용 할인
        System.out.println(">>> 전략 3: VIP 전용 할인으로 변경");
        calculator.setDiscountStrategy(DiscountStrategyFactory.createVipDiscount("GOLD", 15));
        DiscountResult result3 = calculator.calculateDiscount(order);
        System.out.println(result3);
        System.out.println();

        System.out.println("=".repeat(60) + "\n");
    }

    private static void demonstrateStrategyComparison() {
        System.out.println("=== 5. 전략 비교 및 최적화 데모 ===");

        // 고가 상품 대량 구매 시나리오
        Product tv = new Product("P006", "OLED TV", 2500000, "전자제품", "LG");
        Product soundbar = new Product("P007", "사운드바", 400000, "전자제품", "삼성");

        Customer vipCustomer = new Customer("C007", "김대표", "PLATINUM");
        vipCustomer.addPurchase(5000000); // 기존 많은 구매
        for (int i = 0; i < 20; i++) {
            vipCustomer.addPurchase(200000); // 충성 고객
        }

        ShoppingCart vipCart = new ShoppingCart("CART007", vipCustomer);
        vipCart.addProduct(tv, 1);
        vipCart.addProduct(soundbar, 1);

        System.out.println("VIP 고객 대량 구매 시나리오:");
        vipCart.showCart();

        Order vipOrder = vipCart.createOrder();
        DiscountCalculator calculator = vipCart.getDiscountCalculator();

        // 비교할 전략들
        List<DiscountStrategy> strategies = List.of(
                DiscountStrategyFactory.createPercentageDiscount(10),
                DiscountStrategyFactory.createFixedAmountDiscount(300000),
                DiscountStrategyFactory.createTieredDiscount(),
                DiscountStrategyFactory.createVipDiscount("PLATINUM", 18, 5),
                DiscountStrategyFactory.Presets.bestDeal()
        );

        // 모든 전략 비교
        calculator.compareStrategies(vipOrder, strategies);

        // 최적 전략 추천
        System.out.println("=== 최적 전략 추천 ===");
        DiscountResult bestResult = null;
        DiscountStrategy bestStrategy = null;

        for (DiscountStrategy strategy : strategies) {
            calculator.setDiscountStrategy(strategy);
            DiscountResult result = calculator.calculateDiscount(vipOrder);

            if (bestResult == null || result.getDiscountAmount() > bestResult.getDiscountAmount()) {
                bestResult = result;
                bestStrategy = strategy;
            }
        }

        System.out.println("추천 전략: " + bestStrategy.getStrategyName());
        System.out.println("최대 절약: ₩" + String.format("%,.0f", bestResult.getDiscountAmount()));
        System.out.println();
    }
}