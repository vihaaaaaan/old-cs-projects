public class AssessmentSqrt2 {

  // You will need this constant for one problem.
  public static final double C = 299792458.0;

  // Write methods here. They should be public but not static.
  public double force(double mass, double acc) {
    return mass*acc;
  }
  public double energy(double mass) {
    return mass*C*C;
  }
  public double distance(double a, double b) {
    return Math.abs(a-b);
  }
  public double distance2d(double x1, double y1, double x2, double y2) {

  }
  public double manhattanDistance(double x1, double y1, double x2, double y2) {

  }
  public String exicted(String a) {
    System.out.print(a+"!!!");
  }

}
