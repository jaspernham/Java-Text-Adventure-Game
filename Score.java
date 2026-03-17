/* This is the Score class, and is responsible for keeping track of the
player's accuracy during the game. This is done through a correct and incorrect
method, which the correct method adds a counter for a correct answer as well as
a total questions counter, but the incorrect method only adds a value to the
totalquestions. The accuracy method can then take the two values and
calculate the percentage of correct answers using Math.round. This can then
be called at the end of the game. */
public class Score{

  private int correctAnswers;
  private int totalQuestions;

  public void correct(){
    correctAnswers = correctAnswers + 1;
    totalQuestions = totalQuestions + 1;
  }

  public void incorrect(){
    totalQuestions = totalQuestions + 1;
  }

  public double accuracy(){
    if (totalQuestions == 0){
      return 0;
    }
    return Math.round((double) correctAnswers / totalQuestions * 100);
  }
}
