import java.io.*;
import java.io.File;
import java.util.*;

public class StudentData {

  private File csv;

  public StudentData(String a) {
    this.csv = new File(a);
  }

  public int countStudents() throws IOException {
    String line = "";
    int count = 0;
    Scanner scan = new Scanner(csv);
    if (scan.hasNextLine()) scan.nextLine();
    while (scan.hasNextLine()) {
      line = scan.nextLine();
      count++;
    }
    return count;
  }

  public String highestGPA() throws IOException {
    String line = "";
    double highest = 0.0;
    String highestLine = "";
    Scanner scan = new Scanner(csv);
    if (scan.hasNextLine()) scan.nextLine();
    while (scan.hasNextLine()) {
      line = scan.nextLine();
      String[] data = line.split(",");
      if (Double.parseDouble(data[1]) > highest) {
        highest = Double.parseDouble(data[1]);
        highestLine = line;
      }
    }
    String[] highestData = highestLine.split(",");
    return highestData[0] + " (gpa: " + highestData[1] + ")";
  }

  public double averageGPA() throws IOException {
    String line = "";
    double count = 0.0;
    Scanner scan = new Scanner(csv);
    if (scan.hasNextLine()) scan.nextLine();
    while (scan.hasNextLine()) {
      line = scan.nextLine();
      String[] data = line.split(",");
      count += Double.parseDouble(data[1]);
    }
    return (double) count / countStudents();
  }

  public int countByGradeAndLC(int a, String b) throws IOException {
    String line = "";
    int count = 0;
    Scanner scan = new Scanner(csv);
    if (scan.hasNextLine()) scan.nextLine();
    while (scan.hasNextLine()) {
      line = scan.nextLine();
      String[] data = line.split(",");
      if ((Integer.parseInt(data[2]) == a) && data[3].equals(b)) {
        count++;
      }
    }
    return count;
  }
}
