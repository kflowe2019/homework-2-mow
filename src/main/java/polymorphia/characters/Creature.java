package polymorphia.characters;

public class Creature {
    private final String name;
    private double health;

    public Creature(String name, Double startingHealth) {
        this.name = name;
        this.health = startingHealth;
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

    public void fight(Adventurer adventurer) {
        adventurer.takeDamage(1.0); // does 1 damage
    }

    public boolean isAlive() {
        return health > 0;
    }
}
