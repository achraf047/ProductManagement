/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package labs.pm.data;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @author $ {USER}
 **/

/**
 * Product class represents properties and behaviors of product objects.
 * <br>
 * each product has his own id, name and price
 * <br>
 * and has a discount  calculated based on a
 * {@link DISCOUNT_RATE discount rate}
 *
 * @author Achraf
 * @version 1.0
 **/
public class Product {
    private int id;
    private String name;
    private BigDecimal price;
    /**
     * The standard discount rate applied to all products (10%).
     */
    public static final BigDecimal DISCOUNT_RATE = BigDecimal.valueOf(0.1);
    private Ratings rating;

    public Product(int id, String name, BigDecimal price, Ratings rating) {
        this.id = id;
        this.rating = rating;
        this.price = price;
        this.name = name;
    }

    public Product() {
        this(0, "no name", BigDecimal.valueOf(0));
    }

    public Product(int id, String name, BigDecimal price) {
        this(id, name, price, Ratings.NOT_RATED);
    }

    public Ratings getRating() {
        return rating;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Product applyRating(Ratings rating) {
        return new Product(id, name, price, rating);
    }

    /**
     * Calculates discount based on product price and
     * {@link DISCOUNT_RATE discount rate}
     *
     * @return a {@link  java.math.BigDecimal Bigdecimal}
     * valueof discount
     */
    public BigDecimal getDiscount() {
        return price.multiply(DISCOUNT_RATE).setScale(2, RoundingMode.HALF_UP);
    }
}
