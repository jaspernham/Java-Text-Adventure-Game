/* This is the abstract class for monster types. The current monster types is
an EasyMonster as well as a BossMonster. This abstract class sets up the health
of the monster as well as damage to the monster, by subtracting from
the monsters health. The constructor intializes the starting health
value of the monster, and then tickDamage applies the damage and also ensures
that the health doesn't reach below zero. 
*/
public abstract class Monster{

  protected int health;

  public Monster(int fullHealth){ // constructor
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
}
