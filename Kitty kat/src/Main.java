import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Welcome to my coding project for fun, in this program I had the intention to create a silly game
 * about KittyKats and see which cat gets Obese first.
 * this game could be classified as a Gambling game (without spending any amount of money).
 * Have fun trying it out!
 * @author mattri
 * @version 1.1
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("RACE TO OBESITY");

        /**
         * Every time you are going to add a new KittyKat, to the household, you have to put the "gameEnd" parameter
         * at the end, so that the game could end correctly.
         * Otherwise, your program could run indefinetely.
         */
        AtomicBoolean gameEnd = new AtomicBoolean(false);

        /**
         * Copy the following pattern to create a new Kittykat:
         * KittyKat [nickname] = new KittyKat(String name, int age, String favFood, gameEnd {!NECESSARY!})
         */
        Household kittyWorldHouse = new Household("kittyWorldHouse");
        KIttyKat mattri = new KIttyKat("Johann joseph Wenzel Graf Radetzky Von Radez", 2, "Pasta", gameEnd);
        KIttyKat clementine = new KIttyKat("Henry VIII", 2, "Women", gameEnd);
        KIttyKat alex = new KIttyKat("pneumonoultramicroscopicsilicovolcanoconiosis", 2, "Tiger", gameEnd);
        KIttyKat shin = new KIttyKat("Jane Doe", 2, "Lettuce", gameEnd);
        KIttyKat tin = new KIttyKat("Gayicon", 18,"Men", gameEnd);
        KIttyKat juni = new KIttyKat("Fizz", 3,"Dragons", gameEnd);
        KIttyKat fork = new KIttyKat("jacky", 1,"seeds", gameEnd);

        /**
         * Add your cat to the houseHold
         */

        kittyWorldHouse.getKitties().add(mattri);
        kittyWorldHouse.getKitties().add(clementine);
        kittyWorldHouse.getKitties().add(alex);
        kittyWorldHouse.getKitties().add(shin);
        kittyWorldHouse.getKitties().add(tin);
        kittyWorldHouse.getKitties().add(fork);
        kittyWorldHouse.getKitties().add(juni);

        /**
         * And finally, see who gets obese first!
         */

        ExecutorService cachedExecutor = Executors.newCachedThreadPool();
        try {
            for (KIttyKat kitty : kittyWorldHouse.getKitties()) {
                cachedExecutor.submit(kitty);
            }
            cachedExecutor.shutdown();
        }catch (Exception e){
            System.out.println("Game ended!!!");
        }
    }
}