package myClasses;

import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class StorySimulator {

    private static void setSpeedFromInput() throws speedIsNullException{
        boolean speedCorrect = false;
        Scanner scanner = new Scanner(System.in);
        float newSpeed;
        while (!speedCorrect) {
            speedCorrect = true;
            // 1. Создаём локации
            try {
                System.out.println("Введите скорость");
                newSpeed = scanner.nextFloat();

                if (newSpeed > 0)
                {
                    System.out.println("Корректная скорость");
                    Character.setSpeed(newSpeed);
                }
                else {
                    throw new speedIsNullException("Скорость должна быть больше 0");
                }

            } catch (InputMismatchException e) {
                speedCorrect = false;
                System.err.println("Ошибка: введено не числовое значение! Попробуйте снова");
                scanner.nextLine();
                }
        }
        scanner.close();
    }

    public static void Story() {
        Random rand = new Random();

        try{
            setSpeedFromInput();
        } catch (speedIsNullException e) {
            throw new RuntimeException(e);
        }


        Location home = new Location(0, 0);
        Location caveLoc = new Location(10, 15);

        // 2. Создаём пещеру (композиция)
        Cave cave = new Cave(caveLoc, true); // пустая, пепел остыл

        // 3. Создаём персонажей
        Сipollino cipollino = new Сipollino("Сipollino", 100, Emotion.HAPPY, new Location(10, 10), false);
        Hero reiska = new Hero("rediska", Emotion.NEUTRAL, new Location(-10, -10));
        Hero friend = new Hero("rediska", Emotion.NEUTRAL, new Location(-10, -10));
        Enemy enemy1 = new Enemy("Enemy1", Emotion.ANGRY, new Location(10, 10), true);
        Enemy enemy2 = new Enemy("Enemy2", Emotion.ANGRY, new Location(10, 10), true);

        // 4. Создаём группу (агрегация)
        Group group = new Group();
        group.addMember(reiska);
        group.addMember(friend);

        // 5. Основной сценарий
        System.out.println("--- STORY BEGINS ---");

        enemy1.act();
        enemy2.act();
        cipollino.setEmotion(Emotion.HAPPY);
        System.out.println("\"We've disabled two dangerous enemies for now,\" he thought.");


        // Редиска идёт домой
        cipollino.moveTo(home);

        // Остальные идут в пещеру
        group.moveGroupTo(cave.getLocation());
        System.out.println("\nReiska and the others went to the cave to tell everything to Cipollino.");

        // Проверяем пещеру
        System.out.println("\nThey entered the cave...");
        System.out.println(cave.checkSigns());

        if (cave.isEmpty()) {
            System.out.println("Obviously, the fire hasn't been lit for at least two days.");
            // Вариативность: если пещера пуста, группа принимает решение
            if (rand.nextBoolean()) {
                group.broadcast("Let's wait for Cipollino here!");
            } else {
                group.broadcast("We need to find Cipollino elsewhere!");
            }
        } else {
            System.out.println(cipollino.getName() + " is in the cave!");
            cipollino.tellStory();
        }

    }
}
