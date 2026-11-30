
package shop;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
public class Product {

    private int id;
    private String name;
    private double price;
    private String description;
    private Category category;

    @Override
    public String toString() {
        return "ID: " + id
                + " | Назва: " + name
                + " | Ціна: " + price + " грн"
                + " | Категорія: " + category.getName()
                + " | Опис: " + description;
    }
}
