package myClasses;
import java.util.concurrent.TimeUnit;

public abstract class Character {
    private String name;
    private Emotion emotion;
    private Location location;
    private static float speed;

    public Character(String name, Emotion emotion, Location location) {
        this.name = name;
        this.emotion = emotion;
        this.location = location;
    }

    public abstract void act();

    public void moveTo(Location newLocation) {
        double distance = Math.sqrt(Math.pow(this.location.x() - newLocation.x(), 2) + Math.pow(this.location.y() - newLocation.y(), 2));
        this.location = newLocation;
        System.out.println(name + " start moving with " + this.emotion + " to (" + newLocation.x() + ", " + newLocation.y() + ")");

        long pauseMillis = (long) (distance / speed);
        try {
            TimeUnit.MILLISECONDS.sleep(pauseMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Пауза прервана: " + e.getMessage());
        }
        System.out.println(name + " end moving to (" + newLocation.x() + ", " + newLocation.y() + ")");
    }
    
    public static void setSpeed(float newSpeed) {Character.speed = newSpeed;}
    public String getName() { return name; }
    public Emotion getEmotion() { return emotion; }
    public void setEmotion(Emotion emotion) { this.emotion = emotion; }
    public Location getLocation() { return location; }
}
