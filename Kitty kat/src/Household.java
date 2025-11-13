import java.util.ArrayList;
import java.util.List;

public class Household {

    private List<KIttyKat> kitties = new ArrayList<>();
    private String name;

    public Household(String name) {
        this.name = name;
    }

    public Household(List<KIttyKat> kitties, String name) {
        this.kitties = kitties;
        this.name = name;
    }

    public List<KIttyKat> getKitties() {
        return kitties;
    }

    public void setKitties(List<KIttyKat> kitties) {
        this.kitties = kitties;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
