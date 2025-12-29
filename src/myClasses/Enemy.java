package myClasses;

public class Enemy extends Character {
    private boolean isDefeated;

    public Enemy(String name, Emotion emotion, Location location, boolean isDefeated) {
        super(name, emotion, location);
        this.isDefeated = isDefeated;
    }

    @Override
    public void act() {
        if (isDefeated) {
            retreat();
        } else {
            attack();
        }
    }

    public void attack() {
        System.out.println(getName() + " attacks fiercely!");
    }

    public void retreat() {
        System.out.println(getName() + " retreats, defeated.");
    }
}