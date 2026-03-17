import java.util.*;

/* This class is the represents the final Boss in the game. This extends from
the abstract Monster class and overrides the tick damage to simulate
toughness / armor of the monster. The constructor intializes the health
of the boss monster to be higher then the EasyMonster, using super to refer
to the parent class. The tickDamage method is overrode, and prints a message
to tell the user that the monster is tougher. The parent class damage method
is then called.
*/
public class BossMonster extends Monster{
  private Random rand = new Random();

  public BossMonster(){
    super(30);
  }

  public void tickDamage(int damage){
    IO.println("The bosses armor deflected some of your attack!");
    super.tickDamage(damage - 1);
  }

}
