/*
 * Just add test methods like the one shown below.
 */

public class Geometry {

  public double perimeterOfSquare(double side) {
    return side * 4;
  }

  public double midpoint(double a, double b) {
    return a + ((b - a) / 2);
  }

  public double hypotenuse(double a, double b) {
    return Math.sqrt((Math.pow(a, 2)) + (Math.pow(b, 2)));
  }

  public double perimeterOfRectangle(double w, double l) {
    return 2 * (w + l);
  }

  public double areaOfSquare(double a) {
    return a * a;
  }

  public double areaOfRectangle(double a, double b) {
    return a * b;
  }

  public double areaOfTriangle(double b, double h) {
    return (b * h) / 2;
  }

  public double areaOfTrapezoid(double a, double b, double c) {
    return ((a + b) / 2) * c;
  }

  public double areaOfCircle(double a) {
    return a * a * Math.PI;
  }

  public double surfaceAreaOfSphere(double a) {
    return (areaOfCircle(a)) * 4;
  }

  public double volumeOfSphere(double a) {
    return ((double) 4 / 3) * Math.PI * (a * a * a);
  }

  public double circumferenceOfCircle(double a) {
    return 2 * Math.PI * a;
  }

  public double curvedSurfaceAreaOfCylinder(double r, double h) {
    return (circumferenceOfCircle(r)) * h;
  }

  public double totalSurfaceAreaOfCylinder(double r, double h) {
    return ((circumferenceOfCircle(r)) * h) + (2 * (areaOfCircle(r)));
  }

  public double volumeOfCylinder(double r, double h) {
    return (areaOfCircle(r)) * h;
  }

  public double curvedSurfaceAreaOfConeFromSlantHeight(double r, double h) {
    return Math.PI * r * h;
  }

  public double totalSurfaceAreaOfConeFromSlantHeight(double r, double h) {
    return curvedSurfaceAreaOfConeFromSlantHeight(r,h) + areaOfCircle(r);
  }

  public double totalSurfaceAreaOfConeFromHeight(double r, double h) {
    return totalSurfaceAreaOfConeFromSlantHeight(r, (hypotenuse(r, h)));
  }

  public double volumeOfCone(double r, double h) {
    return (areaOfCircle(r)) * (h / 3);
  }
  // Add more methods here ...
}
