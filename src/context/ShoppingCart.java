package context;

import model.Customer;
import model.DiscountResult;
import model.Order;
import model.Product;
import strategy.DiscountStrategy;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private String cartId;
    private Customer customer;
    private List<CartItem> items;
    private DiscountCalculator discountCalculator;

    public ShoppingCart(String cartId, Customer customer) {
        this.cartId = cartId;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.discountCalculator = new DiscountCalculator();
    }

    public void addProduct(Product product, int quantity) {
        // 기존 상품이 있으면 수량 추가, 없으면 새로 추가
        CartItem existingItem = items.stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            System.out.println(product.getName() + " 수량 추가: " + existingItem.getQuantity() + "개");
        } else {
            items.add(new CartItem(product, quantity));
            System.out.println(product.getName() + " 장바구니에 추가: " + quantity + "개");
        }
    }

    public void removeProduct(String productId) {
        items.removeIf(item -> item.getProduct().getId().equals(productId));
        System.out.println("상품이 장바구니에서 제거되었습니다.");
    }

    public Order createOrder() {
        String orderId = "ORD-" + System.currentTimeMillis();
        Order order = new Order(orderId, customer);

        for (CartItem cartItem : items) {
            order.addItem(cartItem.getProduct(), cartItem.getQuantity());
        }

        return order;
    }

    public DiscountResult applyDiscountStrategy(DiscountStrategy strategy) {
        discountCalculator.setDiscountStrategy(strategy);
        Order order = createOrder();
        return discountCalculator.calculateDiscount(order);
    }

    public String getCartId() { return cartId; }
    public Customer getCustomer() { return customer; }
    public List<CartItem> getItems() { return items; }
    public DiscountCalculator getDiscountCalculator() { return discountCalculator; }

    public void showCart() {
        System.out.println("=== 장바구니 내역 ===");
        System.out.println("고객: " + customer);
        System.out.println("상품 목록:");

        double total = 0;
        for (CartItem item : items) {
            double itemTotal = item.getProduct().getPrice() * item.getQuantity();
            total += itemTotal;
            System.out.printf("  %s x %d = ₩%,.0f%n",
                    item.getProduct().getName(), item.getQuantity(), itemTotal);
        }

        System.out.printf("총 금액: ₩%,.0f%n", total);
        System.out.println();
    }

    public static class CartItem {
        private Product product;
        private int quantity;

        public CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public Product getProduct() { return product; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}