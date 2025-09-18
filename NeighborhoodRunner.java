import org.code.neighborhood.*;

public class NeighborhoodRunner {
  public static void main(String[] args) {

BackgroundPainter sam = new BackgroundPainter();
    ObjectPainter bill = new ObjectPainter();
    ObjectPainter apollo = new ObjectPainter();
    CloudPainter craig = new CloudPainter();


    
sam.setPaint(1000);
    bill.setPaint(1000);
    apollo.setPaint(4);
        //sets paint to 8 so painter finishes in right place to utilize the paintbox method in the CloudPainter class.
    craig.setPaint(8);
sam.paintBackground("blue");

  sam.paintRow("green");
    sam.turnAround();
    while(sam.canMove()){
      sam.move();
    }
    bill.turnRight();
bill.move();
    bill.move();
bill.move();
bill.move();
bill.move();
bill.move();
bill.move();
bill.move();
bill.move();
bill.move();
bill.move();
bill.move();
bill.move();
bill.move();

    bill.paintTrunk("brown");
    bill.paintLeaves("green");
    apollo.paintSun("yellow");
    
    craig.move();
        craig.move();
    craig.move();
    craig.move();
    craig.move();
    craig.move();
craig.turnRight();
    craig.move();
    craig.turnLeft();
    craig.paintCloud("white");
    craig.move();
    craig.move();
    craig.turnLeft();
craig.move();
    craig.move();
    craig.move();
    craig.move();
    craig.move();
    craig.move();
    //sets paint to 8 so painter finishes in right place to utilize the paintbox method in the CloudPainter class.
    craig.setPaint(8);
    craig.paintCloud("white");

    
    

  }
}