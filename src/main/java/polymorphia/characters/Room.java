package polymorphia.characters;

public class Room {
    private final String name;
    private final java.util.List<Room> neighbors = new java.util.ArrayList<>();
    private Adventurer adventurer;
    private Creature creature;

    public Room(String name) { this.name = name; }

    // add once, no self-links
    public void addNeighbor(Room room) {
        if (room != null && room != this && !neighbors.contains(room)) {
            neighbors.add(room);
        }
    }

    public java.util.List<Room> neighbors() { return neighbors; }

    public boolean hasAdventurer() {
        return adventurer != null && adventurer.isAlive();
    }
    public boolean hasCreature()   {
        return creature != null && creature.isAlive();
    }

    public void enter(Adventurer adv) {
        this.adventurer = adv;
    }
    public void enter(Creature cre) {
        this.creature   = cre;
    }

    public void leaveAdventurer() {
        this.adventurer = null;
    }
    public void leaveCreature(){
        this.creature   = null;
    }

    public Adventurer getAdventurer() {
        return adventurer;
    }
    public Creature getCreature(){
        return creature;
    }

    public Room randomNeighbor(java.util.Random rand) {
        if (neighbors.isEmpty()) return this;
        return neighbors.get(rand.nextInt(neighbors.size()));
    }

    // Pretty printing
    public String printLine() {
        StringBuilder sb = new StringBuilder(name).append(":\n");
        if (hasAdventurer()) {
            sb.append("Adventurer ").append(adventurer.getName())
                    .append("(health: ").append(adventurer.getHealth()).append(") is here\n");
        }
        if (hasCreature()) {
            sb.append("Creature ").append(creature.getName())
                    .append("(health: ").append(creature.getHealth()).append(") is here\n");
        }
        return sb.toString();
    }
}
