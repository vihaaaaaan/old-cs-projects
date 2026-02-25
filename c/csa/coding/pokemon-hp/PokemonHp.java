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
    Scanner scan = new Scanner(csv);
    while (scan.hasNextLine()) {
      line = scan.nextLine();
    }
    String[] data = line.split(",");
    return data[1] + " (hp: " + data[4] + "): " + data[9];
  }
}
