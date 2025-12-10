import model.Food;
import model.constants.Colour;

public class Main {
    public static void main(String[] args) {
        // Создаём продукты
        Food meat = new model.Meat(5, 100);                     // Мясо: 5 кг по 100 руб/кг
        Food appleRed = new model.Apple(10, 50, Colour.RED);    // Красные яблоки: 10 кг по 50 руб/кг
        Food appleGreen = new model.Apple(8, 60, Colour.GREEN); // Зелёные яблоки: 8 кг по 60 руб/кг

        // Формируем корзину
        Food[] products = {meat, appleRed, appleGreen};
        service.ShoppingCart cart = new service.ShoppingCart(products);

        // Результаты расчётов
        System.out.println("Общая стоимость без скидок: " + cart.totalSumWithoutDiscounts());
        System.out.println("Общая стоимость со скидками: " + cart.totalSumWithDiscounts());
        System.out.println("Стоимость вегетарианских продуктов: " + cart.vegetarianProductsSum());
    }
}