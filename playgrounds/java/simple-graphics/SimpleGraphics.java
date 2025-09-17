import com.gigamonkeys.bhs.graphics.*;

import java.awt.Color;
import java.awt.Graphics;


public class SimpleGraphics implements ImageGenerator {

  // You can put whatever code you want in this method. When it is run it will
  // create an image of size width x height which will be displayed over on the
  // right. If you want to make a complex image you may want to define new
  // methods to draw different parts and then call them from this method.
  // (You'll need to pass the Graphics object g to those methods.)
  public void draw(Graphics g, int width, int height) {
    g.setColor(Color.WHITE);
    g.fillRect(0, 0, width, height);
    int radius = 100;
    g.setColor(Color.BLUE);
    g.fillOval(width / 2-radius, height /2-radius, 200, 200);
    g.fillOval(width / 4-radius, height /2-radius, 200, 200);
    g.fillOval((width / 4)*3-radius, height /2-radius, 200, 200);
    g.fillOval(width/2-50, height/8-25, 50, 50);
    g.fillOval(width/2, height/8-25, 50, 50);
    g.drawRect(width/2-50, height/8-25, 100, 50, 5);

  }

}
