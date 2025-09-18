import org.code.neighborhood.*;
public class ObjectPainter extends BackgroundPainter {
/**
  *paints the trunk of the tree
  */
  public void paintTrunk(String color) {

  turnLeft();
    paint(color);
move();
paint(color);
  move();
paint(color);
  move();
paint(color);
turnAround();
move();
turnRight();
    move();
    paint(color);
        move();
    paint(color);
        move();
    paint(color);
        move();
    paint(color);
    move();
      paint(color);
    turnLeft();
    move();
    paint(color);
    turnLeft();
        move();
    paint(color);
        move();
    paint(color);
        move();
    paint(color);
        move();
    paint(color);
  
  }
  /**
* paints the leaves on the tree. Used 
after paint trunk.
**/
  public void paintLeaves(String color) {
    turnAround();
    move();
    move();
    move();
    move();
    turnLeft();
    move();
    paint(color);
      turnRight();
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    turnRight();
    paintBox(color);
    
  }
  /**
 * paints a box. Used to fill empty spaces.
 Fills in space left behind by paintLeaves.
  **/
  public void paintBox(String color){
    move();
    paint(color);
    move();
      paint(color);
    turnLeft();
    move();
    paint(color);
    turnLeft();
    move();
    paint(color);
  }
  /**
*paints the sun. Used when painter in instantiated in top left corner. 
must be facing east.
  **/
  public void paintSun(String color){
    move();
    turnRight();
    move();
    move();
    turnAround();
    //uses paintBox method to make the sun.
    paintBox(color);
    
  }
  
  
}