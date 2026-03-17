import java.util.*;

/* This is the Introduction class. This is responsible for the story telling as
well as the pausing of the game to prompt user input to continue. The intro
method displays the opening story describing the premise and context,
and the interact method is used to pause between story segments so that the
player can read the text instead of getting a large paragraph all at once. The
interact method can also be reused for cases when a monster is defeated or
encounters something, so that the player can read and continue whenever they
are ready. This is done by passing in a scanner and validating that the input
can only be enter, and while it is enter, the story continues.
*/

public class Introduction{
  public void intro(Scanner enter){
    IO.println("You're on a routine flight, enjoying the movie and food given by the flight attendants.");
    interact(enter);
    IO.println("The lights of the plane suddenly begin flickering, and heavy turbulence begins to ensue.");
    interact(enter);
    IO.println("You black out, waking up on the aisle of the crashed plane, to see a man holding your son and leaving the wrecked fuselage.");
    interact(enter);
    IO.println("You finally wake up hours later, to the plane split in half, crash landed into a forest.");
    interact(enter);
    IO.println("There are no survivors in sight.");
    interact(enter);
    IO.println("You collect food and water in the plane, and loot the scattered suitcases.");
    interact(enter);
    IO.println("When you exit the wreckage of the plane, you see that you are deep in a dense forest, with an eerily feeling of being watched.");
    interact(enter);
    IO.println("In order to find your son and progress to get off the island, you must answer Java questions correctly. Wrong answers will summon monsters that will attack you, fight to survive.");
    interact(enter);
    IO.println("You begin to search the crash site for supplies...");
    interact(enter);
  }

  public void interact(Scanner enter){
    IO.println("Press Enter to continue.");
    String input = enter.nextLine();

    while(!input.equals("")){
      IO.println("Please only press Enter to continue.");
      input = enter.nextLine();
    }
  }
}
