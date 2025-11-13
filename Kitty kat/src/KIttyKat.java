import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class KIttyKat implements Runnable {

    private final Random random = new Random();
    private String name;
    private int age;
    private KIttyKat bestFriend;
    private String favFood;
    private int obesety;
    private final AtomicBoolean gameEnd;

    public KIttyKat(String name, int age, String favFood, AtomicBoolean gameEnd) {
        this.name = name;
        this.age = age;
        this.favFood = favFood;
        this.obesety = random.nextInt(0, 20);
        this.gameEnd = gameEnd;
    }

    public void play() {
        obesety -= 2;
        System.out.println("Kitty kat " + name + " is playing... (-3% obesity: " + obesety + ")");
    }

    public void sleep() {
        System.out.println("Kitty kat " + name + " is sleeping...");
    }

    public void eat() {
        obesety += 5;
        System.out.println("Kitty Kat " + name + " is eating " + favFood + "... (+5% obesity: " + obesety + ")");
    }

    @Override
    public void run() {
        while (!gameEnd.get()) {
            try {
                switch (random.nextInt(1, 4)) {
                    case 1:
                        play();
                        Thread.sleep(2000);
                        System.out.println();
                        break;
                    case 2:
                        sleep();
                        Thread.sleep(8000);
                        System.out.println();
                        break;
                    case 3:
                        eat();
                        Thread.sleep(4000);
                        System.out.println();
                        break;
                    default:
                        System.out.println("random is wrong");
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (this.obesety >= 75) {
                System.out.println("Kitty Kat " + name + " is OBESE");
                System.out.println("Game ended");
                gameEnd.set(true);
            }
        }
        Thread.currentThread().interrupt();
    }
}