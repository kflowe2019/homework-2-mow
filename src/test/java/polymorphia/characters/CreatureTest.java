package polymorphia.characters;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CreatureTest {

    @Test
    public void testConstructor() {
        Creature hero = new Creature("Orc", 5.0);
        assertEquals("Orc", hero.getName());
        assertEquals(5.0, hero.getHealth());
    }
}