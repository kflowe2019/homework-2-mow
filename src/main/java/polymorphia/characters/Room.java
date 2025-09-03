package polymorphia.characters;

public class Room {
    private final String name;
    private final java.util.List<Room> neighbors = new java.util.ArrayList<>();
    private Adventurer adventurer;   // at most one
    private Creature creature;       // at most one

    Room(String name) { this.name = name; }

    void addNeighbor(Room room){
        if(room != null && neighbors.contains(room) && room != this){
            neighbors.add(room);
        }
    }

    java.util.List<Room> neighbors() {
        return neighbors;
    }

    boolean has_adventurer(){
        return (adventurer != null && adventurer.isAlive());
    }

    boolean has_creature(){
        return (creature != null && creature.isAlive());
    }

    void enter_adventurer(Adventurer adv){
        this.adventurer = adv;
    }

    void enter_Creature(Creature cre){
        this.creature = cre;
    }

    Adventurer getAdventurer() {
        return adventurer;

    }

    Creature getCreature()     {
        return creature;
    }

    Room Random_neighbor(java.util.Random rand){
        if(neighbors.isEmpty()) {
            return this;
        }
        return neighbors.get(rand.nextInt(neighbors.size()));

    }
}
