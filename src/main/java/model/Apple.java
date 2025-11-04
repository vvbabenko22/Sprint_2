package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food {
    private String color;

    public Apple(double amount, double price, String color) {
        super(amount, price, true); // Яблоко — вегетарианский продукт
        this.color = color;
    }

    @Override
    public double getDiscount() {
        if (color.equals(Colour.RED)) {
            return Discount.APPLE_RED_DISCOUNT; // Красные яблоки получают скидку 60%
        }
        return 0;
    }

    @Override
    public double calculateTotalPrice() {
        return amount * price;
    }

    @Override
    public double calculateTotalPriceWithDiscount() {
        return calculateTotalPrice() * (1 - getDiscount() / 100);
    }
}