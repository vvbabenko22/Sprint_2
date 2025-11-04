package service;

import model.Food;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    // Общая сумма товаров без учёта скидок
    public double totalSumWithoutDiscounts() {
        double sum = 0;
        for (Food item : items) {
            sum += item.calculateTotalPrice();
        }
        return sum;
    }

    // Общая сумма товаров с учётом скидок
    public double totalSumWithDiscounts() {
        double sum = 0;
        for (Food item : items) {
            sum += item.calculateTotalPriceWithDiscount();
        }
        return sum;
    }

    // Сумма всех вегетарианских продуктов без учёта скидок
    public double vegetarianProductsSum() {
        double sum = 0;
        for (Food item : items) {
            if (item.isVegetarian()) {
                sum += item.calculateTotalPrice();
            }
        }
        return sum;
    }
}