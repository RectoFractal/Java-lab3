package myClasses;

public class Hero extends Character implements Messenger {
    public Hero(String name, Emotion emotion, Location location) {
        super(name, emotion, location);
    }

    @Override
    public void act() {
        System.out.println(getName() + " is planning a rescue mission.");
    }

    @Override
    public void sendMessage(String message, Character recipient) {
        System.out.println(getName() + " sends: \"" + message + "\" to " + recipient.getName());
    }

}