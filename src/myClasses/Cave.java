package myClasses;

public class Cave {
    private boolean isEmpty;
    private Location location;

    public Cave(Location location, boolean isEmpty) {
        this.location = location;
        this.isEmpty = isEmpty;
    }

    public String checkSigns() {
        if (isEmpty) {
            return "The cave is empty. The ashes are cold — no fire for at least two days.";
        } else {
            return "Someone is here! The fire is still warm.";
        }
    }

    // Геттеры
    public Location getLocation() { return location; }
    public boolean isEmpty() { return isEmpty; }
}
