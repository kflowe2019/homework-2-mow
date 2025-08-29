package polymorphia.characters;

public class Creature {
    private final String name;
    private double health;

    public Creature(String name, Double health) {
        this.name = name;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public double getHealth() {
        return health;
    }

    public void takeDamage(double damage) {
        this.health -= damage;
    }
}
