package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator: keeps the wrapped item and forwards to it. Subclasses only say what they add.
 */
public abstract class ItemDecorator implements Item {
    private final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item must not be null");
        }
        this.item = item;
    }

    /** Extra price added by this decoration. */
    protected abstract double extraPrice();

    /** Extra description added by this decoration. */
    protected abstract String extraDescription();

    @Override
    public double getPrice() {
        return item.getPrice() + extraPrice();
    }

    @Override
    public String getDescription() {
        return item.getDescription() + ", " + extraDescription();
    }
}
