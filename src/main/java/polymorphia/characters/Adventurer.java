package polymorphia.characters;


public class Adventurer {
    private final String name;
    private double health;

    public Adventurer(String name, Double startingHealth) {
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

    public void fight(Creature creature) {
        creature.takeDamage(2.0); // does 2 damage
    }

    public boolean isAlive() {
        return health > 0;
    }
}