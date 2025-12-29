package myClasses;

import java.util.ArrayList;

public class Group {
    private static ArrayList<Hero> members;

    public Group() {
        this.members = new ArrayList<>();
    }

    public void addMember(Hero hero) {
        members.add(hero);
        System.out.println(hero.getName() + " joined the group.");
    }

    public void broadcast(String message) {
        System.out.println("Group message: \"" + message + "\"");
        for (Hero member : members) {
            member.sendMessage(message, member);
        }
    }

    public ArrayList<Hero> getMembers() {
        return members;
    }

    public void moveGroupTo(Location newLocation)
    {
        System.out.println("Group start moving");
        for (Hero member : members)
        {
            member.moveTo(newLocation);
        }
        System.out.println("Group end moving");
    }
}
