package model;

public class Meat extends Food {
    public Meat(double amount, double price) {
        super(amount, price, false); // Мясо не является вегетарианским продуктом
    }

    @Override
    public double calculateTotalPrice() {
        return amount * price;
    }

    @Override
    public double calculateTotalPriceWithDiscount() {
        return calculateTotalPrice() * (1 - getDiscount() / 100);
    }

    @Override
    public boolean isVegetarian() {
        return false;
    }
}