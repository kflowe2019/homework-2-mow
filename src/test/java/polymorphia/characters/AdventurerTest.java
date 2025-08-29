package polymorphia.characters;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdventurerTest {

    @Test
    public void testAdventurerCreate() {
        Adventurer hero = new Adventurer("Hero", 10.0);
        assertEquals("Hero", hero.getName());
        assertEquals(10.0, hero.getHealth());
    }

    @Test
    void testFightingAdventurer(){
        //Arrange
        Creature ogre = new Creature("Gollum", 5.0);
        Adventurer hobbit = new Adventurer("Bilbo", 10.0);

        //Act
        hobbit.fight(ogre);
        ogre.fight(hobbit);

        //Assert
        assertEquals(3.0, ogre.getHealth()); // adventurer does 2 dmg
        assertEquals(9.0, hobbit.getHealth()); // creature does 1 dmg
    }
}