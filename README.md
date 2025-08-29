[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/eBBE_9xf)
# Polymorphia Homework Sequence

This sequence of homework assignments is designed to 
give you practice in OO design and implementation using
the four pillars of OO:

* Abstraction
* Polymorphism
* Inheritance
* Encapsulation

Along with the SOLID principles:

* Single Responsibility Principle
* Open for Extension; Closed for Modifications
* Liskov Substitution Principle (IS-A relationship)
* Interface Fidelity Principle 
* Dependency Injection

And the key patterns that are discussed in this class:

* Factory (Simple, Factory Method, Abstract)
* Builder
* Strategy
* Decorator
* Facade
* Adapter
* Observer
* Decorator
* Singleton

# CSCI 4448/5448 - Homework 2: Inheritance and Encapsulation

**Value: 45 Points**

The purpose of this homework is to start our adventure game, which we will use as a learning vehicle for
most of the semester. Our game, initially simple, will become more sophisticated with each assignment. In this
homework, we are concentrating on OO design, learning Java, and getting into the rhythm of developing code as
a team in a Test-Driven manner.

Put all team members' names here:

    Name: Hannah Murtha, Kenneth Flowe 
    Java Version: Your Java Version Here
    Your test coverage screenshot Here

For all code submissions, the following will be required:

* The project builds with Gradle and runs successfully
* The code has meaningful names for everything: variables, methods, classes, interfaces, etc. (1% off for each bad name)
* No "magic" numbers (1% off for each magic number).
* The project has unit tests with 100% method coverage. This does not mean you need a
  separate test for each method. You should have separate test classes
  for each non-trivial class. Yes, you can test everything with one class,
  but we should strive to have a test class for each non-trivial class. One exception is that
  you can have one test class for all character/player classes.
* To get your test coverage screenshot, you can use the built-in code coverage in IntelliJ. Instead of just running
  one test, you can right-click on the test directory and select "Run 'All Tests' with Coverage".
  This will run all your tests and give you a coverage report. You can then click on the "Coverage" tab at the bottom
  of the IDE to see the coverage results. You can take a screenshot of this tab to include in your README.md file.
* You MUST include a screenshot of your method coverage from your IDE in your README.md file! It should look something
  like this:
  ![](images/CodeCoverageScreenshot.png)
* This README.md file describing the details of your implementation

For this assignment, you need to also do the following:

* Include two text files with the contents of your output run. Each text file shows a complete game. They should look
  different, since there is randomness in this game. These should be referenced and viewable in your README.md file.

This is a group assignment, as will be all the remaining homework assignments.
You will submit a URL to your GitHub Classroom repository.

# Polymorphia: An OOP Saga

This homework is the first of many where we'll be building a self-playing (initially)
game called **Polymorphia: An OOP Saga**.

We’ll be building up this project gradually, with the patterns we learn in class.
For this assignment, we create a very minimal version.

In Polymorphia, our Adventurer stumbles upon the entrance to a long-lost buried structure (Maze or Cave) that
consists of a network of interconnected rooms, like this:

```
[Room 1]----[Room 2]
|             |    
|             |    
[Room 3]----[Room 4]
```

In our maze/cave, there exists an Adventurer and a Creature. These should be randomly
placed in one of the rooms. Both characters should have the following qualities:

Name: set at construction
Health: 5

You are free to add other fields as you see fit to implement the assignment. Use inheritance to
keep things DRY.

A room might contain an live Creature and/or an live Adventurer.
Assign each to a random room when the maze/cave is constructed.
Play proceeds like this:

1. If a live Adventurer and a live Creature are in the same room, they fight.
2. An Adventure/Creature is alive if their health is greater than 0.
3. Regardless of the outcome of the fight, both the Adventurer and the Creature lose half a point (0.5) of health.
4. If they are not in the same room, the Adventurer moves to a random neighboring room. Moving costs the adventure a
   quarter point (0.25) of health.
5. That is it for each turn.
6. The game ends when either the Adventurer or the Creature dies.

For each room, if the room contains both the Adventurer and the Creature, then they fight.
If the room only contains the Adventurer they move to a random neighboring room and lose 0.25 health points for moving.
If the room is empty or only contains the Creature, nothing happens.

A “fight” occurs like this:

    The Adventurer and the Creature both roll a 6-sided die.
    If they roll the same number, nothing happens and the turn ends.
    If one value is greater than the other, the difference is subtracted from the health of the loser. 
    That ends the turn.

The game proceeds through multiple turns until either all the Adventurers or all the Creatures are dead.

Hence, if the Adventurer and the Creature are in the same room, they will fight each
subsequent turn until one of them dies.

When the game is run, it should print out the state of Polymorphia after every turn.
It should look something like this:

```shell
Starting play...
Polymorphia MAZE: turn 1
Northwest:
Northeast:
Creature Ogre(health: 3) is here
Southwest:
Southeast:
Adventurer Bilbo(health: 5) is here

Polymorphia MAZE: turn 2
Northwest:
Northeast:
Adventurer Bilbo(health: 4.75) is here
Creature Ogre(health: 3) is here
Southwest:
Southeast:

Polymorphia MAZE: turn 3
Northwest:
Northeast:
Adventurer Bilbo(health: 4.75) is here
Creature Ogre(health: 2) is here
Southwest:
Southeast:

Polymorphia MAZE: turn 4
Northwest:
Northeast:
Adventurer Bilbo(health: 0) is here
Creature Ogre(health: 2) is here
Southwest:
Southeast:

Boo, the Creatures won!
```

Some of the classes you *might* create are the following (you can use these names or your own names):

- Polymorphia
- Maze/Cave
- Room

You are free to create any classes you see fit. In general, each class will have a corresponding test class
in the src/test/java directory and in the same package as the source class. This test class should be named
in this format:

    <SourceClassName>Test

    example: RoomTest

One test is given for you, though it does not compile. It defines
the top-level class (Polymorphia) and two methods that must be implemented to get the test to pass.
You are free to change the constructor call, but the other two lines should be left unchanged.
This test will be how you'll run the game. There is no need for a *main* method. For right now and
in the next few homeworks, we'll be running this game from tests only.

# Picking a Random Element from a List

Sometimes you may need to select a random character, room, or neighbor from an existing list.  
This can be done easily with Java’s `Random` class.

### Example

```
private final List<Character> characters = new ArrayList<>();
private final List<Room> neighbors = new ArrayList<>();

private static final Random rand = new Random();

// Pick a random character
Character randomCharacter = characters.get(rand.nextInt(characters.size()));

// Pick a random neighbor room
Room randomNeighbor = neighbors.get(rand.nextInt(neighbors.size()));
```

# Submission and Grading

The submission will be a URL to the GitHub repository. The repository should contain well-structured OO Java
code for the Polymorphia simulation, the two captured text files with the program results requested,
and a README file that has the names of the team members, the Java version,
and any other comments on the work – including documenting any assumptions or interpretations of the problem.
Only one URL submission is required per team.

## Rubric

- 15 points for readable, OO-style code: Code should be commented if necessary, but self-documenting names are
  preferred.
  Include citations (URLs) of any code from external sources. Concentrate on writing cohesive code with minimal coupling
  and maximum encapsulation.
- 15 points for correctly structured output: Submit the output generated from running your game. Indicate which test was
  run to produce this output.
- 15 points for the required tests. Include a screenshot of your code coverage.

## Github Guidelines

All code submissions for this course will be managed through GitHub Classroom.
Since Homework 2 is a team assignment, only one repository submission is required per team. Hence, please do the
following:

* TEAM-MEMBER-1 generates the repository.
* TEAM-MEMBER-1 adds TEAM-MEMBER-2 as a collaborator with write permissions.

ONLY ONE of the team members submits the repository link in Canvas. You'll both get credit for the submission.

Please do not make the repositories public since this violates the Honor Code.
Please note that repositories not established using the GitHub Classroom link will not be considered valid for
submission.

Please contact the class staff if you encounter technical difficulties or have questions about the setup process.

## Overall Project Guidelines

Assignments will be accepted late for one day only with a penalty of 10%.
After that, assignments will be given a 0 and will not be graded.

Use office hours, e-mail, or Piazza to reach the class staff regarding homework/project questions or if you have issues
completing the assignment.



