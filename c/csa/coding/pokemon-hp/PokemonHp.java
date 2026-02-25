import java.io.*;
import java.util.*;
import java.io.File;

public class PokemonHp {
  private File csv;
  public PokemonHp (String a){
    this.csv=new File(a);
  }
  public String highestHitPoints(){
    Scanner scan = new Scanner(csv);
    while(scan.hasNextLine()){
      return System.out.println(scan.nextLine);
    }
  }
}