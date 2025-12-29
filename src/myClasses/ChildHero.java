package myClasses;

public class ChildHero extends Hero {
    private boolean isTired;

    public ChildHero(String name, int health, Emotion emotion, Location location, boolean isTired) {
        super(name, emotion, location);
        this.isTired = isTired;
    }

    @Override
    public void act() {
        if (isTired) {
            System.out.println(getName() + " is too tired to act.");
        } else {
            System.out.println(getName() + " plays and explores.");
        }
    }


    public void tellStory() {
        System.out.println(getName() + " tells a story about the adventure.");
    }
}
