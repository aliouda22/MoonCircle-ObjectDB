package moon_circle;

import javax.persistence.*;

// Relationship entity: Customer (1) --- (*) GameOrder (*) --- (1) Game
@Entity
public class GameOrder {
    @Id
    @GeneratedValue
    private int id;

    @ManyToOne
    @JoinColumn(name = "customer", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "game", nullable = false)
    private Game game;

    private int quantity;
    private double totalPrice;

    public GameOrder() {
    }

    public GameOrder(Customer customer, Game game, int quantity) {
        this.customer = customer;
        this.game = game;
        this.quantity = quantity;
        this.totalPrice = game.getPrice() * quantity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Game getGame() { return game; }
    public void setGame(Game game) { this.game = game; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    @Override
    public String toString() {
        return "Order[" + id + "] " + customer.getName() + " bought " + quantity + " x "
                + game.getName() + " = " + totalPrice + " LE";
    }
}
