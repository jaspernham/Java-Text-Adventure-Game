
import java.io.*;
import java.util.*;
public class JavaGame {

  public static Random r = new Random();
  public static Score score = new Score();
  public static Introduction introduction = new Introduction();
  public static final int fullHealth = 100;
// Arrays below used to store incorrect questions answered, to repeat during boss fight.
  public static String[] incorrectQuestions = new String[1000];
  public static String[] incorrectQuestionAnswers = new String[1000];
  public static int incorrectCounter = 0;
  public static String[] incorrectA = new String[1000];
  public static String[] incorrectB = new String[1000];
  public static String[] incorrectC = new String[1000];
  public static String[] incorrectD = new String[1000];


/* This is the main entry point into the program. This initializes two scanners,
one for user input and one for requesting for user to press enter. The introduction
then runs, passing the enter scanner. After the introduction, The main game loop runs,
with the two scanners passed in. */
  public static void main(String[] args) throws FileNotFoundException {
    Scanner terminal = new Scanner(System.in);
    Scanner enter = new Scanner(System.in);
    introduction.intro(enter);
    startGame(terminal, enter);
  }

/* This is the main game loop, being responsible for the game progression and leveling.
A scanner is first set up to read regular questions from a file as well as
monster questions when the user gets into a monster encounter. A player object
with full health is created. The main level loop runs, and continues while
there are still questions, the player is alive, and the player has not reached
the final level. The loop calls round, which asks the player a java question.
if a player answers incorrectly, a monster encounter occurs. After the round
ends, the level is increased and story text is displayed. At the final level, a
boss monster is summoned. The accuracy is also kept track of in case the
player dies or survives and wins. The accuracy is then printed. */
  public static void startGame(Scanner terminal, Scanner enter) throws FileNotFoundException{
    Scanner readQuestion = new Scanner(new File("questions.txt"));
    Scanner readMonsterQuestion = new Scanner(new File("monsterquestions.txt"));
    Player player = new Player(fullHealth);
    int level = 0;
    int win = 10;

    while (readQuestion.hasNextLine() && player.getHealth() > 0 && level < win){
      player = round(terminal, readQuestion, readMonsterQuestion, player, enter, level);
      level = level + 1;

      if (player.getHealth() <= 0){
        break;
      }

      if (level == 1){
        IO.println("You find a deserted camp...");
        introduction.interact(enter);
      } else if (level == 3){
        IO.println("You move deeper into the dense forest. The trees block out the sun...");
        introduction.interact(enter);
      } else if (level == 5){
        IO.println("You discover an abandoned campsite. Something feels wrong...");
        introduction.interact(enter);
      } else if (level == 7){
        IO.println("You enter a dark cave. Strange symbols line the walls...");
        introduction.interact(enter);
      } else if (level == win - 1){
        IO.println("You approach a monster village...and find a scroll with all your failed questions...");
        introduction.interact(enter);
        player = monster(terminal, readMonsterQuestion, player, enter, level); // force boss fight even if questions are correct
      } else {
      }

    }
    double accuracy = score.accuracy();
    if (player.getHealth() <= 0){ // gets player health from player class
      IO.println("YOU HAVE DIED!");
      IO.println("Your accuracy in answering questions correctly was: " + accuracy + "%");
    } else {
      IO.println("CONGRATULATIONS, YOU FOUND YOUR SON AND ESCAPED!!");
      IO.println("Your accuracy in answering questions correctly was: " + accuracy + "%");
    }
    introduction.interact(enter);
  }

/* When called, this goes through one iteration of questions. The method
reads questions from the questions.txt file, and determines
if the question read is multiple choice (MC) or true false (TF). The questions
generally start at multiple choice and later as the story progresses gets
quicker by moving to true false questions. If the question in the file scanned is
multiple choice, it reads the question, then reads the choices line by line and
stores them in an array called choices. If the player answers correctly by validating input
for A B C or D, score.correct() is called to keep track of accuracy and the round
ends and the player proceeds. If the player answered incorrectly, score.incorrect()
is called to keep track of accuracy, and the question and choices are
stored for the later boss fight to be repeated. A monster encoutner also starts.
If the question was true false, the question and answer is stored. The
player is prompted for input (and validates the answer). If the true/false
question was answered correctly the player continues safetly. If the true
false question was answered incorrectly,the player takes random damage
from the environment. The game then continues and returns updated player health.
*/
  public static Player round(Scanner terminal, Scanner readQuestion, Scanner readMonsterQuestion, Player player, Scanner enter, int level) throws FileNotFoundException{
    String questionType = readQuestion.nextLine();
      if (questionType.equals("MC")){
        String question = readQuestion.nextLine();
        IO.println();

        String [] choices = new String[4];
        for (int i = 0; i < 4; i++){
          choices[i] = readQuestion.nextLine();
        }

        String correct = readQuestion.nextLine();
        IO.println(question);

        char letter = 'A'; // A is 65, B is 66, etc
        for (int i = 0; i < 4; i++){
          IO.println(letter + ". " + choices[i]);
          letter = (char)(letter + 1);
        }
        IO.println("Enter the correct answer: A, B, C, or D.");
        String answer = terminal.nextLine();
        while(!answer.equalsIgnoreCase("A") && !answer.equalsIgnoreCase("B") && !answer.equalsIgnoreCase("C") && !answer.equalsIgnoreCase("D")){
          IO.println("Please only enter A, B, C, or D.");
          answer = terminal.nextLine();
        }

        if (answer.equalsIgnoreCase(correct)) {
          score.correct();
          IO.println("Correct answer. You survive the night and progress toward finding your son. ");
          introduction.interact(enter);
        } else {
          score.incorrect();
          incorrectQuestions[incorrectCounter] = question;
          incorrectQuestionAnswers[incorrectCounter] = correct;
          incorrectA[incorrectCounter] = choices[0];
          incorrectB[incorrectCounter] = choices[1];
          incorrectC[incorrectCounter] = choices[2];
          incorrectD[incorrectCounter] = choices[3];
          incorrectCounter = incorrectCounter + 1;

          IO.println("Incorrect answer. A monster has snuck up behind you and attacked! You must defeat the monster to continue.");
          introduction.interact(enter);
          IO.println();
          player = monster(terminal, readMonsterQuestion, player, enter, level);
        }
        IO.println();

      } else if (questionType.equals("TF")){
        String question = readQuestion.nextLine();
        String correct = readQuestion.nextLine();

        IO.println(question + " (true/false)");
        String answer = terminal.nextLine();
        while(!answer.equalsIgnoreCase("true") && !answer.equalsIgnoreCase("false")){
          IO.println("Please only enter true or false.");
          answer = terminal.nextLine();
        }

        if (answer.equalsIgnoreCase(correct)){
          score.correct();
          IO.println("Correct Answer. You survive the night and progress toward finding your son.");
          introduction.interact(enter);
        } else {
          score.incorrect();
          String[] events = {
            "Incorrect! You ran into a thorn bush while exploring.", "Incorrect! A large branch fell on you.", "Incorrect! You tripped over a rock.", "Incorrect! The starvation settles in.", "Incorrect! You ate a poisonous berry.", "Incorrect! You slipped and fell."};
        // randomizes events when you answer wrong
          IO.println(events[r.nextInt(events.length)]);
          player.tickDamage(8 + r.nextInt(5)); // calls damage method from player class. passes in a random damage value.
          IO.println("Current health = " + player.getHealth());
          introduction.interact(enter);
        }
        IO.println();
      } else {
        throw new IllegalArgumentException("Invalid question type in questions.txt file");
      }
      return player; // returns player health
    }

/*
This method is called during a monster encounter. When it is called, a monster
object is created, EasyMonster for the basic monster fights, and BossMonster for
the final fight. Monster is an abstract class, and that makes it so other
monster types can be added in future improvements/additions. For the basic
monster fights, the combat works similarly to the round method, but in this case
only asks true false questions from the monsterquestions.txt file.
If the player answers correctly, the monster takes damage. If the player answers
incorrectly the player takes damage. The damage values has a base amount of
damage and adds on an additional randomized damage. The EasyMonster also scales
health with level, starting at 12 health points and additing 1 health point per
level. After the monster is defeated (unless player dies), the player recovers
a small random amount of health and then the player object is returned with an
updated health. If the questions run out, the file is reset.
For the boss fight, the boss asks the player the multiple choice
questions that the answered incorrectly.The boss monster has more health points
and also takes less damage. After all the incorrect questions are asked
and answered, the true false questions are continued until the player dies
or the boss is defeated, with a victory message at the end.
*/
  public static Player monster(Scanner terminal, Scanner readMonsterQuestion, Player player, Scanner enter, int level) throws FileNotFoundException{

    Monster monster = new EasyMonster(12 + level); // scales monster health with level
    if (level != 9){
      IO.println("Monster HP = " + monster.getHealth());

    }
    if (level == 9){
      IO.println("A monster has appeared with your son as hostage!");
      introduction.interact(enter);
      IO.println("This monster appears much larger than the others...");
      introduction.interact(enter);
      IO.println("Defeat the monster to save your son! The monster knows all the multiple choice questions you answered incorrectly...");
      introduction.interact(enter);
      monster = new BossMonster(); // extends Bossmosnter from monster class
      IO.println("Boss Health: " + monster.getHealth());
      introduction.interact(enter);


      for (int i = 0; i < incorrectCounter && monster.getHealth() > 0 && player.getHealth() > 0 ; i++){ // repeats incorrect questions
        IO.println(incorrectQuestions[i]);
        IO.println("A. " + incorrectA[i]);
        IO.println("B. " + incorrectB[i]);
        IO.println("C. " + incorrectC[i]);
        IO.println("D. " + incorrectD[i]);
        IO.println("Enter the correct answer: A, B, C, or D.");
        String answer = terminal.nextLine();

        while(!answer.equalsIgnoreCase("A") && !answer.equalsIgnoreCase("B") && !answer.equalsIgnoreCase("C") && !answer.equalsIgnoreCase("D")){
          IO.println("Please only enter A, B, C, or D.");
          answer = terminal.nextLine();
        }

        if (answer.equalsIgnoreCase(incorrectQuestionAnswers[i])){
          score.correct();
          IO.println("Correct Answer. You attacked the boss monster!");
          monster.tickDamage(3 + r.nextInt(3));
          IO.println("Current Monster Health = " + monster.getHealth());
        } else {
          score.incorrect();
          IO.println("Incorrect Answer. The boss monster attacked you!.");
          player.tickDamage(8 + r.nextInt(5));
          IO.println("Current health = " + player.getHealth());
        }
        introduction.interact(enter);
      }
    }

    while (monster.getHealth() > 0 && player.getHealth() > 0){
      if (!readMonsterQuestion.hasNextLine()){
        readMonsterQuestion = new Scanner(new File("monsterquestions.txt")); // resets file if questions run out
      }
      String questionType = readMonsterQuestion.nextLine();
      if (questionType.equals("TF")){
        String question = readMonsterQuestion.nextLine();
        String correct = readMonsterQuestion.nextLine();

        IO.println(question + " (true/false)");
        String answer = terminal.nextLine();
        while(!answer.equalsIgnoreCase("true") && !answer.equalsIgnoreCase("false")){
          IO.println("Please only enter true or false.");
          answer = terminal.nextLine();
        }

        if (answer.equalsIgnoreCase(correct)){
          score.correct();
          IO.println("Correct Answer. You attacked the monster!");
          monster.tickDamage(3 + r.nextInt(3));

          IO.println("Current Monster Health = " + monster.getHealth());
        } else {
          score.incorrect();
          IO.println("Incorrect Answer. The monster attacked you!.");
          player.tickDamage(8 + r.nextInt(5));
          IO.println("Current health = " + player.getHealth());
        }
        introduction.interact(enter);
      }
    }
        if (monster.getHealth() <= 0){
          IO.println("You defeated the monster!");
          IO.println("You rested and found food and supplies.");
          player.heal(2 + r.nextInt(4)); // randomize health regen, 2-5 back
          IO.println("Current health: " + player.getHealth());
          IO.println();
        }
    return player;
  }







}
