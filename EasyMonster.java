/* This is the EasyMonster class. This inherits all the behavior from the abstract
monster class. I intitially planned to add more specific features to the
basic monster, but figured keeping monster.java abstract and having the
possibility of adding new monsters in the future would be better. This would
leave room for updates and improvements.
*/
public class EasyMonster extends Monster{

  public EasyMonster(int health){
    super(health);
  }
}
