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
    int h = 0;
    int w = 0;
    if (width >= height * 1.9) {
      h = ((int) (height * 0.9) / 13) * 13;
      w = (int) ((h * 3) / 2.0);
    } else {
      w = (int) (width * 0.9);
      h = ((int) ((w * 2.0) / 3) / 13) * 13;
    }
    int h1 = height / 2 - (h / 2);
    int w1 = width / 2 - (w / 2);
    g.setColor(Color.white);
    g.fillRect(w1, h1, w, h);
    int d = (int) ((h * 3) / 5.0);
    g.setColor(Color.red);
    g.fillOval((width / 2) - (d / 2), (height / 2) - (d / 2), d, d);
  }
}
