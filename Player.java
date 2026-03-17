/* This is the Player class. This class is responsible for keeping track of
the player stats, such as the health damage and healing amounts. A health value
is passed in, and a getHealth method when called will return how much
health the player has currently. The tickDamage method will then pass in a
damage method to effectively subtract the players health. If the players health
is below 0, the value is reset to 0. This makes sure player health cannot
be negative and also signifies that the player has died. The heal method
is used when the player regains health such as from a random event after a
monster encounter. This is done by adding a random passed heal amount to
the health. The health is reset to 100 if the health + heal amount is more then
100, so that the Player health cannot exceed 100.
*/
public class Player {

  private int health;

  public Player(int fullHealth){
    health = fullHealth;
  }

  public int getHealth(){
    return health;
  }

  public void tickDamage(int damage){
    health = health - damage;
    if (health < 0){
      health = 0;
    }
  }

  public void heal(int amt){
    health = health + amt;
    if (health > 100){
      health = 100;
    }
  }

}
