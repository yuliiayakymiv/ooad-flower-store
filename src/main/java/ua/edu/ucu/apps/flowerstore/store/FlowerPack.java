package ua.edu.ucu.apps.flowerstore.store;

import ua.edu.ucu.apps.flowerstore.flower.Flower;

/** Several flowers of one kind. */
public class FlowerPack {
    private final Flower flower;
    private final int quantity;

    public FlowerPack(Flower flower, int quantity) {
        if (flower == null) {
            throw new IllegalArgumentException("Flower must not be null");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must not be negative");
        }
        this.flower = new Flower(flower);
        this.quantity = quantity;
    }

    public Flower getFlower() {
        return new Flower(flower);
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return flower.getPrice() * quantity;
    }
}
