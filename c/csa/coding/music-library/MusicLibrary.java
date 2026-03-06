import com.gigamonkeys.bhs.assignments.reference.Track;
import java.io.*;
import java.util.*;

public class MusicLibrary {

  private File csv;

  public MusicLibrary(String a) {
    csv = new File(a);
  }

  public Track parseRow(String[] a) {
    Track t = new Track(
      a[0],
      a[1],
      Integer.parseInt(a[2]),
      Integer.parseInt(a[3]),
      Integer.parseInt(a[4])
    );
    return t;
  }
}
