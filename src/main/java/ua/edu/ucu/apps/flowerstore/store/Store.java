package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.List;
import ua.edu.ucu.apps.flowerstore.flower.Flower;

public class Store {
    private final List<Flower> flowers = new ArrayList<>();

    public void add(Flower flower) {
        if (flower == null) {
            throw new IllegalArgumentException("Flower must not be null");
        }
        flowers.add(flower);
    }

    public List<Flower> search(FlowerSpec spec) {
        if (spec == null) {
            return List.copyOf(flowers);
        }
        return flowers.stream().filter(spec::matches).toList();
    }
}
