package polymorphia.characters;


public class Polymorphia {
    double def_health = 5.0 ;
    private final Maze maze = new Maze();
    private final Adventurer adventurer = new Adventurer("Bilbo", def_health);
    private final Creature   creature   = new Creature("Ogre",  def_health);
    private final Die d6 = new Die(6);   // fight die
    private int turn = 0;

    public Polymorphia() {
        placeActors();
    }

    // places creature or adventurer randomly using dice
    private void placeActors() {
        java.util.List<Room> rooms = maze.Rooms();
        Room advenuturerRoom = rooms.get(new Die(rooms.size()).roll() - 1);
        Room creatureRoom = rooms.get(new Die(rooms.size()).roll() - 1);
        advenuturerRoom.enter(adventurer);
        creatureRoom.enter(creature);
    }

    /** one turn; return true when the game is over after this turn */
    public boolean step(){
        turn++;

        Room aRoom = roomOf(adventurer);
        Room cRoom = roomOf(creature);

        if (adventurer.isAlive() && creature.isAlive() && aRoom == cRoom) {
            // fight: roll d6 each; higher roll deals the difference
            int aRoll = d6.roll();
            int cRoll = d6.roll();
            if (aRoll != cRoll) {
                int diff = Math.abs(aRoll - cRoll);
                if (aRoll > cRoll) {
                    creature.takeDamage(diff);
                } else{
                    adventurer.takeDamage(diff);
                }
            }
            // both lose 0.5 after any fight
            adventurer.takeDamage(0.5);
            creature.takeDamage(0.5);
        } else if (adventurer.isAlive()) {
            // move adventurer to a random neighbor; movement costs 0.25
            java.util.List<Room> nbs = aRoom.neighbors();
            if (!nbs.isEmpty()) {
                Room next = nbs.get(new Die(nbs.size()).roll() - 1);
                aRoom.leaveAdventurer();
                next.enter(adventurer);
            }
            adventurer.takeDamage(0.25);
        }

        return  !(adventurer.isAlive() && creature.isAlive());
    }


    public String printState() {
        StringBuilder sb = new StringBuilder();
        sb.append("Polymorphia MAZE: turn ").append(turn).append("\n");
        sb.append(maze.nw.printLine()).append("\n");
        sb.append(maze.ne.printLine()).append("\n");
        sb.append(maze.sw.printLine()).append("\n");
        sb.append(maze.se.printLine()).append("\n");
        return sb.toString();
    }

    //runs for the duration of the game: so until someone dies or winner
    public String run() {
        StringBuilder log = new StringBuilder("Starting play...\n");
        while (true) {
            boolean over = step();
            log.append(printState()).append("\n");
            if (over) break;
        }
        String result = adventurer.isAlive()
                ? "Hooray, the Adventurer won!"
                : "Boo, the Creatures won!";
        log.append(result).append("\n");
        System.out.print(log.toString());
        return result;
    }

    // helpers to find which room holds each actor
    private Room roomOf(Adventurer a) {
        for (Room r : maze.Rooms()) if (r.getAdventurer() == a) return r;
        throw new IllegalStateException("Adventurer not in any room");
    }
    private Room roomOf(Creature c) {
        for (Room r : maze.Rooms()) if (r.getCreature() == c) return r;
        throw new IllegalStateException("Creature not in any room");
    }
}
