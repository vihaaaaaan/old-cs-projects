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
    return Math.sqrt(Math.pow((x2-x1),2) + Math.pow((y2-y1),2));
  }
  public double manhattanDistance(double x1, double y1, double x2, double y2) {
    return Math.abs(x1-x2) +Math.abs(y1-y2);
  }
  public String excited(String a) {
    return a+"!!!";
  }
  public String doubleTalk(String a) {
    return a+" "+a;
  }
  public String excitedDoubleTalk(String a){
    return a+" "+a+"!!!";
  }
  public double toCenter(double a, double b) {
    return (a-b)/2;
  }
  public double randomCoordinate() {
    return Math.random()*2.0;
  }
  public double graphicalCoordinate(double a, double b, double c) {
    return b+(a/2.0)*c;
  }


}
