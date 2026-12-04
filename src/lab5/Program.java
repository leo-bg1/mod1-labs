package lab5;

import java.util.LinkedList;
import java.util.Queue;

public class Program {

    static Queue<ShoppingBasket> baskets =
            new LinkedList<>();

    public static void main(String[] args) {
    	Zoo zoo = new Zoo();

//        ShoppingBasket basket1 = new ShoppingBasket();

//        basket1.add(new ShoppingBasketItem(
//                "Apples", 2, 1.50));

//        basket1.add(new ShoppingBasketItem(
//                "Bread", 1, 1.20));

//        baskets.add(basket1);

//        ShoppingBasket basket2 = new ShoppingBasket();

//        basket2.add(new ShoppingBasketItem(
//                "Milk", 1, 1.60));

//        baskets.add(basket2);

//        ShoppingBasket basket3 = new ShoppingBasket();

//        basket3.add(new ShoppingBasketItem(
//                "Rice", 1, 2.50));

//        baskets.add(basket3);

//        processBaskets();
    }

    public static void processBaskets() {

        while (!baskets.isEmpty()) {

            ShoppingBasket basket = baskets.poll();

            System.out.println("Processing basket:");

            basket.displayItems();

            System.out.println();
        }
    }
}