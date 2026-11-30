
package shop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in, "UTF-8");

        // Створення категорій
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        // Створення товарів
        Product product1 = new Product(
                1,
                "Ноутбук",
                19999.99,
                "Ноутбук для роботи та ігор",
                electronics
        );

        Product product2 = new Product(
                2,
                "Смартфон",
                12999.50,
                "Смартфон з великим екраном",
                smartphones
        );

        Product product3 = new Product(
                3,
                "Навушники",
                2499.00,
                "Бездротові навушники",
                accessories
        );

        // Створення каталогу товарів
        List<Product> catalog = new ArrayList<>();

        catalog.add(product1);
        catalog.add(product2);
        catalog.add(product3);

        // Створення кошика
        Cart cart = new Cart();

        // Історія замовлень
        List<Order> orders = new ArrayList<>();

        // Головне меню
        while (true) {

            System.out.println("\n================================");
            System.out.println("       ІНТЕРНЕТ-МАГАЗИН");
            System.out.println("================================");
            System.out.println("1. Переглянути каталог товарів");
            System.out.println("2. Додати товар до кошика");
            System.out.println("3. Переглянути кошик");
            System.out.println("4. Оформити замовлення");
            System.out.println("5. Видалити товар з кошика");
            System.out.println("6. Історія замовлень");
            System.out.println("7. Пошук товарів");
            System.out.println("0. Вийти");
            System.out.println("================================");

            int choice = readInt(scanner, "Виберіть опцію: ");

            switch (choice) {

                case 1:

                    System.out.println("\nКаталог товарів:");

                    for (Product product : catalog) {
                        System.out.println(product);
                    }

                    break;

                case 2:

                    int addId = readInt(
                            scanner, "Введіть ID товару: "
                    );

                    Product selectedProduct = null;

                    for (Product product : catalog) {

                        if (product.getId() == addId) {
                            selectedProduct = product;
                            break;
                        }
                    }

                    if (selectedProduct != null) {

                        cart.addProduct(selectedProduct);

                        System.out.println(
                                "Товар додано до кошика: "
                                + selectedProduct.getName()
                        );

                    } else {
                        System.out.println("Товар не знайдено.");
                    }

                    break;

                case 3:

                    System.out.println(cart);
                    break;

                case 4:

                    if (cart.isEmpty()) {

                        System.out.println(
                                "Кошик порожній. Спочатку додайте товари."
                        );

                    } else {

                        Order order = new Order(cart);

                        orders.add(order);

                        System.out.println(
                                "\nЗамовлення успішно оформлено!"
                        );

                        System.out.println(order);

                        cart.clear();
                    }

                    break;

                case 5:

                    if (cart.isEmpty()) {
                        System.out.println("Кошик порожній.");
                        break;
                    }

                    System.out.println(cart);

                    int removeId = readInt(
                            scanner,
                            "Введіть ID товару для видалення: "
                    );

                    if (cart.removeProductById(removeId)) {

                        System.out.println("Товар видалено.");

                    } else {

                        System.out.println(
                                "Товар у кошику не знайдено."
                        );
                    }

                    break;

                case 6:

                    if (orders.isEmpty()) {

                        System.out.println(
                                "Історія замовлень порожня."
                        );

                    } else {

                        System.out.println("\nІсторія замовлень:");

                        for (int i = 0; i < orders.size(); i++) {

                            System.out.println(
                                    "\nЗамовлення №" + (i + 1)
                            );

                            System.out.println(orders.get(i));
                        }
                    }

                    break;

                case 7:

                    System.out.print(
                            "Введіть назву товару або категорії: "
                    );

                    String search = scanner.nextLine()
                            .trim()
                            .toLowerCase(Locale.ROOT);

                    boolean found = false;

                    for (Product product : catalog) {

                        if (product.getName()
                                .toLowerCase(Locale.ROOT)
                                .contains(search)

                                || product.getCategory()
                                .getName()
                                .toLowerCase(Locale.ROOT)
                                .contains(search)) {

                            System.out.println(product);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Товари не знайдено.");
                    }

                    break;

                case 0:

                    System.out.println(
                            "Дякуємо за використання магазину!"
                    );

                    scanner.close();
                    return;

                default:

                    System.out.println(
                            "Невідома опція. Спробуйте ще раз."
                    );
            }
        }
    }

    // Перевірка правильності введення числа
    private static int readInt(
            Scanner scanner, String message) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextInt()) {

                int value = scanner.nextInt();
                scanner.nextLine();

                return value;

            } else {

                System.out.println(
                        "Помилка! Введіть ціле число."
                );

                scanner.nextLine();
            }
        }
    }
}
