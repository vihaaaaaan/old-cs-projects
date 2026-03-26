import com.gigamonkeys.bhs.graphics.ImageGenerator;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;

public class Flag implements ImageGenerator {

  private static final Color RED = new Color(179, 25, 66);
  private static final Color WHITE = Color.WHITE;
  private static final Color BLUE = new Color(10, 49, 97);

  public void drawFlag(Graphics2D g, int width, int height) {
    flagOutline(g, width, height);
  }

  public void flagOutline(Graphics2D g, int width, int height) {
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
    int y = height / 2 - (hoist / 2);
    int x = width / 2 - (fly / 2);
    g.fillRect(x, y, fly, hoist);
    stripes(g, x, y, fly, hoist);
    union(g, x, y, fly, hoist);
  }

  public void stripes(Graphics2D g, int x, int y, int fly, int hoist) {
    for (int i = 1; i < 13; i += 2) {
      g.setColor(WHITE);
      g.fillRect(x, y + ((hoist / 13) * i), fly, hoist / 13);
    }
  }

  public void union(Graphics2D g, int x, int y, int fly, int hoist) {
    g.setColor(BLUE);
    int unionFly = (int) (fly * (2.0 / 5));
    int unionHoist = ((hoist / 13) * 7);
    g.fillRect(x, y, unionFly, unionHoist);
    drawStars(g, unionFly, unionHoist, x, y, hoist);
  }

  public void drawStars(
    Graphics2D g,
    int unionFly,
    int unionHoist,
    int x,
    int y,
    int hoist
  ) {
    g.setColor(WHITE);
    int starD = (int) ((hoist / 13) * (4 / 5.0));
    double starSpaceVert = (unionHoist / 10.0);
    double starSpaceHorz = (unionFly / 12.0);
    for (int b = 0; b < 9; b++) {
      if (b % 2 == 0) {
        for (
          double i = starSpaceVert;
          i < starSpaceVert * 10;
          i += starSpaceVert * 2
        ) {
          for (
            double j = starSpaceHorz;
            j < starSpaceHorz * 12;
            j += starSpaceHorz * 2
          ) {
            drawStar(g, WHITE, (int) j + x, (int) i + y, starD);
          }
        }
      } else {
        for (
          double i = starSpaceVert * 2;
          i < starSpaceVert * 10;
          i += starSpaceVert * 2
        ) {
          for (
            double j = starSpaceHorz * 2;
            j < starSpaceHorz * 11;
            j += starSpaceHorz * 2
          ) {
            drawStar(g, WHITE, (int) j + x, (int) i + y, starD);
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
  private void drawStar(Graphics2D g, Color c, int x, int y, int d) {
    g.setColor(c);
    g.fillPolygon(makeStar(x, y, d));
  }

  /*
   * This is the entry point invoked by the Graphics2D framework to create your
   * image. You don't need to touch it as it already fills in the grey
   * background and then calls the drawFlag method that you will implement.
   */
  public void draw(Graphics2D g, int width, int height) {
    drawBackground(g, width, height);
    drawFlag(g, width, height);
  }

  /*
   * Fills in the background with gray.
   */
  private void drawBackground(Graphics2D g, int width, int height) {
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
