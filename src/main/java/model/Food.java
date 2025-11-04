package model;

public abstract class Food implements Discountable {
    protected double amount;           // Количество продукта в килограммах
    protected double price;            // Цена за килограмм
    protected boolean isVegetarian;    // Признак: вегетарианский ли продукт

    public Food(double amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }

    public abstract double calculateTotalPrice();                   // Расчёт общей стоимости товара
    public abstract double calculateTotalPriceWithDiscount();       // Расчёт общей стоимости товара со скидкой

}