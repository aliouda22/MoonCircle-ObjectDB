package moon_circle;

import java.util.*;
import javax.persistence.*;

@Entity
@NamedQuery(name = "Game.findAll", query = "SELECT g FROM Game g")
public class Game {
    @Id
    @GeneratedValue
    private int id;
    private String name;
    private String arabicName;
    private double price;      // in LE
    private int minPlayers;
    private int maxPlayers;
    private int minAge;
    private int stock;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GameOrder> orders = new ArrayList<>();

    public Game() {
    }

    public Game(String name, String arabicName, double price, int minPlayers, int maxPlayers, int minAge, int stock) {
        this.name = name;
        this.arabicName = arabicName;
        this.price = price;
        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
        this.minAge = minAge;
        this.stock = stock;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getArabicName() { return arabicName; }
    public void setArabicName(String arabicName) { this.arabicName = arabicName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getMinPlayers() { return minPlayers; }
    public void setMinPlayers(int minPlayers) { this.minPlayers = minPlayers; }

    public int getMaxPlayers() { return maxPlayers; }
    public void setMaxPlayers(int maxPlayers) { this.maxPlayers = maxPlayers; }

    public int getMinAge() { return minAge; }
    public void setMinAge(int minAge) { this.minAge = minAge; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return "Game[" + id + "] " + name + " - " + price + " LE, "
                + minPlayers + "-" + maxPlayers + " players, age " + minAge + "+, stock=" + stock;
    }
}
