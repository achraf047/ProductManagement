/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

import labs.pm.data.Product;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import labs.pm.data.Ratings;


/**
 *labs.pm.app.Shop represents an application that manages products
 * @version 1.0
 * @author Achraf
 * */
void main() {
    Product p1 = new Product(101,"Tea",BigDecimal.valueOf(1.99));
    Product p2 = new Product(102,"Coffe",BigDecimal.valueOf(1.99), Ratings.FOUR_STARS);
    Product p3 = new Product(103,"Cake",BigDecimal.valueOf(3.99), Ratings.FIVE_STARS);
    Product p4 = new Product();
    Product p5 = p3.applyRating(Ratings.THREE_STARS);


    System.out.println(p1.getId() + " " + p1.getName() + " " + p1.getPrice()+ " " + p1.getDiscount()+ " " + p1.getRating().getStars());
    System.out.println(p2.getId() + " " + p2.getName() + " " + p2.getPrice()+ " " + p2.getDiscount()+ " " + p2.getRating().getStars());
    System.out.println(p3.getId() + " " + p3.getName() + " " + p3.getPrice()+ " " + p3.getDiscount()+ " " + p3.getRating().getStars());
    System.out.println(p4.getId() + " " + p4.getName() + " " + p4.getPrice()+ " " + p4.getDiscount()+ " " + p4.getRating().getStars());
    System.out.println(p5.getId() + " " + p5.getName() + " " + p5.getPrice()+ " " + p4.getDiscount()+ " " + p5.getRating().getStars());
}
