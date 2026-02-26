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
}
