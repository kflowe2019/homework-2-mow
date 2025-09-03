package polymorphia.characters;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CreatureTest {

    @Test
    public void testCreatureCreate() {
        Creature hero = new Creature("Orc", 5.0);
        assertEquals("Orc", hero.getName());
        assertEquals(5.0, hero.getHealth());
    }

    @Test
    void testFightingCreature(){
        //Arrange
        Creature ogre = new Creature("Gollum", 5.0);
        Adventurer hobbit = new Adventurer("Bilbo", 10.0);

        //Act
        ogre.fight(hobbit);
        hobbit.fight(ogre);

        //Assert
        assertEquals(3.0, ogre.getHealth()); // adventurer does 2 dmg
        assertEquals(9.0, hobbit.getHealth()); // creature does 1 dmg
    }
}