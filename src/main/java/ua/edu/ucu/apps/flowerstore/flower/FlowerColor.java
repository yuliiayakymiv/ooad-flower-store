package ua.edu.ucu.apps.flowerstore.flower;

/** Flower colours with their hex codes. */
public enum FlowerColor {
    RED("#FF0000"), BLUE("#0000FF"), WHITE("#FFFFFF"), YELLOW("#FFFF00");

    private final String hex;

    FlowerColor(String hex) {
        this.hex = hex;
    }

    @Override
    public String toString() {
        return hex;
    }
}
