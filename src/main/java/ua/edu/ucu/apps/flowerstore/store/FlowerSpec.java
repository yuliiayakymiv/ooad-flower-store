package ua.edu.ucu.apps.flowerstore.store;

import ua.edu.ucu.apps.flowerstore.flower.Flower;
import ua.edu.ucu.apps.flowerstore.flower.FlowerColor;
import ua.edu.ucu.apps.flowerstore.flower.FlowerType;

/** What a customer is looking for. A null field means "any". */
public record FlowerSpec(FlowerType type, FlowerColor color, Double maxPrice) {

    public boolean matches(Flower flower) {
        if (flower == null) {
            return false;
        }
        if (type != null && type != flower.getFlowerType()) {
            return false;
        }
        if (color != null && color != flower.getFlowerColor()) {
            return false;
        }
        return maxPrice == null || flower.getPrice() <= maxPrice;
    }
}
