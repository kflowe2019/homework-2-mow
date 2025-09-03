package polymorphia.characters;

public class Maze {
    final Room nw =  new Room("NW");
    final Room ne = new Room("NE");
    final Room sw =  new Room("SW");
    final Room se =  new Room("SW");

    Maze() {
        connect(nw, ne);
        connect(nw, sw);
        connect(ne, se);
        connect(sw, se);
    }

    private void connect(Room a, Room b){
        a.addNeighbor(b);
        b.addNeighbor(a);
    }

    java.util.List<Room> Rooms() {
        return java.util.Arrays.asList(nw, ne, sw, se);
    }
}
