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
  public String highestHitPoints() throws IOException {
    String line = "";
    Double highest = 0.0;
    String highestLine = "";
    Scanner scan = new Scanner(csv);
    if (scan.hasNextLine()) scan.nextLine();
    while (scan.hasNextLine()) {
      line = scan.nextLine();
      String[] data = line.split(",");
      if (Double.parseDouble(data[1]) > highest) {
        highest = Double.parseDouble(data[4]);
        highestLine = line;
      }
    }
    String[] highestData = highestLine.split(",");
    return highestData[0] + " (gpa: " + highestData[1]+")";
    
  }
}
