package myClasses;

public class Сipollino extends ChildHero {
    public Сipollino(String name, int health, Emotion emotion, Location location, boolean isTired) {
        super(name, health, emotion, location, isTired);
    }

    public void tellStory()
    {
        System.out.println("I've defeated the enemies!");
    }
}