import com.gigamonkeys.bhs.graphics.ImageGenerator;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

public class Flag implements ImageGenerator {

  private static final Color RED = new Color(179, 25, 66);
  private static final Color WHITE = Color.WHITE;
  private static final Color BLUE = new Color(10, 49, 97);

  public void drawFlag(Graphics g, int width, int height) {
    flagOutline(g, width, height);
  }

  public void flagOutline(Graphics g, int width, int height) {
    g.setColor(RED);
    int hoist = 0;
    int fly = 0;
    if (width >= height * 1.9) {
      hoist = ((int) (height * 0.9) / 13) * 13;
      fly = (int) (hoist * 1.9);
    } else {
      fly = (int) (width * 0.9);
      hoist = ((int) (fly / 1.9) / 13) * 13;
    }
    int h1 = height / 2 - (hoist / 2);
    int w1 = width / 2 - (fly / 2);
    g.fillRect(w1, h1, fly, hoist);
    stripes(g, w1, h1, fly, hoist);
    union(g, w1, h1, fly, hoist);
  }

  public void stripes(Graphics g, int w1, int h1, int fly, int hoist) {
    for (int i = 1; i < 13; i += 2) {
      g.setColor(WHITE);
      g.fillRect(w1, h1 + ((hoist / 13) * i), fly, hoist / 13);
    }
  }

  public void union(Graphics g, int w1, int h1, int fly, int hoist) {
    g.setColor(BLUE);
    int w2 = (int) (fly * (2.0 / 5));
    int h2 = ((hoist / 13) * 7);
    g.fillRect(w1, h1, w2, h2);
    drawStars(g, w2, h2, w1, h1, hoist);
  }

  public void drawStars(Graphics g, int w2, int h2, int x, int y, int hoist) {
    g.setColor(WHITE);
    int d = (int) ((hoist / 13) * (4 / 5.0));
    double h3 = (h2 / 10.0);
    double w3 = (w2 / 12.0);
    for (int b = 0; b < 9; b++) {
      if (b % 2 == 0) {
        for (double i = h3; i < h3 * 10; i += h3 * 2) {
          for (double j = w3; j < w3 * 12; j += w3 * 2) {
            drawStar(g, WHITE, (int) j + x, (int) i + y, d);
          }
        }
      } else {
        for (double i = h3 * 2; i < h3 * 10; i += h3 * 2) {
          for (double j = w3 * 2; j < w3 * 11; j += w3 * 2) {
            drawStar(g, WHITE, (int) j + x, (int) i + y, d);
          }
        }
      }
    }
  }

  ////////////////////////////////////////////////////////////////////////
  // You do not need to touch any code below this point. You will use the first
  // method, drawStar, to draw your stars.

  /*
   * Draw a five pointed star of Color c with its center at the coordinates x, y
   * and with a diameter of d.
   */
  private void drawStar(Graphics g, Color c, int x, int y, int d) {
    g.setColor(c);
    g.fillPolygon(makeStar(x, y, d));
  }

  /*
   * This is the entry point invoked by the graphics framework to create your
   * image. You don't need to touch it as it already fills in the grey
   * background and then calls the drawFlag method that you will implement.
   */
  public void draw(Graphics g, int width, int height) {
    drawBackground(g, width, height);
    drawFlag(g, width, height);
  }

  /*
   * Fills in the background with gray.
   */
  private void drawBackground(Graphics g, int width, int height) {
    g.setColor(Color.GRAY);
    g.fillRect(0, 0, width, height);
  }

  /*
   * Make a Polygon representing a star centered at x,y with diameter d.
   */
  private Polygon makeStar(int x, int y, int d) {
    double theta = Math.TAU / 5;
    int r = d / 2;
    // 1.25 to make the stars a bit more chonky
    int r2 = (int) ((1.25 * r * Math.cos(theta)) / Math.cos(theta / 2));

    Polygon star = new Polygon();
    for (int i = 0; i < 5; i++) {
      double a = (i * theta) - Math.TAU / 4;
      addPointOnCircle(star, x, y, r, a);
      addPointOnCircle(star, x, y, r2, a + theta / 2);
    }
    return star;
  }

  /*
   * This is a helper only used in drawStar which exists just to make that code
   * a bit easier to read. It adds a point to the Polygon specified by the x, y
   * at the center of a circle, the radius of the circle, and an angle.
   */
  private void addPointOnCircle(Polygon p, int x, int y, int r, double a) {
    p.addPoint(x + (int) (Math.cos(a) * r), y + (int) (Math.sin(a) * r));
  }
}
