package polymorphia.characters;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdventurerTest {

    @Test
    public void testConstructor() {
        Adventurer hero = new Adventurer("Hero", 10.0);
        assertEquals("Hero", hero.getName());
        assertEquals(10.0, hero.getHealth());
    }

}