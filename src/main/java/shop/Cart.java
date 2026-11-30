
package shop;

import java.util.ArrayList;
import java.util.List;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class Cart {

    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public boolean removeProductById(int id) {

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getId() == id) {
                products.remove(i);
                return true;
            }
        }

        return false;
    }

    public double getTotalPrice() {

        double total = 0;

        for (Product product : products) {
            total += product.getPrice();
        }

        return total;
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public void clear() {
        products.clear();
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    @Override
    public String toString() {

        if (products.isEmpty()) {
            return "Кошик порожній.";
        }

        StringBuilder result =
                new StringBuilder("Товари у кошику:\n");

        for (Product product : products) {
            result.append(product).append("\n");
        }

        result.append("Загальна вартість: ")
                .append(String.format("%.2f", getTotalPrice()))
                .append(" грн");

        return result.toString();
    }
}
