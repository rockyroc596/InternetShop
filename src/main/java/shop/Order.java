
package shop;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
public class Order {

    private final List<Product> products;
    private final double totalPrice;

    @Setter
    private String status;

    public Order(Cart cart) {

        this.products = cart.getProducts();
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове";
    }

    @Override
    public String toString() {

        StringBuilder result =
                new StringBuilder("Замовлення:\n");

        for (Product product : products) {
            result.append(product).append("\n");
        }

        result.append("Загальна вартість: ")
                .append(String.format("%.2f", totalPrice))
                .append(" грн\n");

        result.append("Статус: ").append(status);

        return result.toString();
    }
}
