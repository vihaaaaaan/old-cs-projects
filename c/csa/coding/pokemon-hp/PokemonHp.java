import java.io.*;
import java.io.File;
import java.util.*;

public class PokemonHp {

  private File csv;

  public PokemonHp(String a) {
    this.csv = new File(a);
  }

  public String highestHitPoints() throws IOException {
    String line = "";
    int highest = 0;
    String highestLine = "";
    Scanner scan = new Scanner(csv);
     if ((scan.hasNextLine()) scan.nextLine()){
    while (scan.hasNextLine()) {
      line = scan.nextLine();
      String[] data = line.split(",");
      if (Integer.parseInt(data[4]) > highest) {
        highest = Integer.parseInt(data[4]);
        highestLine = line;
      }
    }
     }
    String[] highestData = highestLine.split(",");

    return highestData[1] + " (hp: " + highestData[4] + "): " + highestData[9];
  }
}
