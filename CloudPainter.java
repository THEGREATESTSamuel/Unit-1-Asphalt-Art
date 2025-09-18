import org.code.neighborhood.*;
public class CloudPainter extends ObjectPainter {
 /**
 * paints clouds in the sky. 
 Must be facing east when starting.
**/

  public void paintCloud(String color){
while(hasPaint()) {
  paint(color);
  move();
   paint(color);
  move();
  turnRight();
  move();
}
  move();
  turnRight();
  move();
  move();
  move();
  turnAround();
  setPaint(4);
 /** 
   *takes the painter to the proper spot where the 
   paintBox method can be utilized to fill in the box
  **/  
  
  paintBox(color);

}

  
}



