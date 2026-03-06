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

  public ArrayList<Track> tracks() throws IOException {
    ArrayList<Track> list = new ArrayList<>();
    Scanner s = new Scanner(csv);
    s.nextLine();
    while (s.hasNextLine()) {
      list.add(parseRow(s.nextLine().split(",")));
    }
    return list;
  }

  public int trackCount() throws IOException {
    int count = 0;
    Scanner s = new Scanner(csv);
    s.nextLine();
    while (s.hasNextLine()) {
      s.nextLine();
      count++;
    }
    return count;
  }

  public Track mostPlayed() throws IOException {
    int playedMost = 0;
    int indexPlayedMost = -1;
    ArrayList<Track> b = tracks();
    for (int i = 0; i < b.size(); i++) {
      if (b.get(i).plays() > playedMost) {
        playedMost = b.get(i).plays();
        indexPlayedMost = i;
      }
    }
    return b.get(indexPlayedMost);
  }

  public Track oldest() throws IOException {
    int playedMost = 2027;
    int indexPlayedMost = -1;
    ArrayList<Track> b = tracks();
    for (int i = 0; i < b.size(); i++) {
      if (b.get(i).year() < playedMost) {
        playedMost = b.get(i).year();
        indexPlayedMost = i;
      }
    }
    return b.get(indexPlayedMost);
  }

  public Track longestTitle() throws IOException {
    int playedMost = 0;
    int indexPlayedMost = -1;
    ArrayList<Track> b = tracks();
    for (int i = 0; i < b.size(); i++) {
      if (b.get(i).title().length() > playedMost) {
        playedMost = b.get(i).title().length();
        indexPlayedMost = i;
      }
    }
    return b.get(indexPlayedMost);
  }

  public int totalPlaytime() throws IOException {
    int count = 0;
    ArrayList<Track> b = tracks();
    for (int i = 0; i < b.size(); i++) {
      count += (b.get(i).duration());
    }
    return count;
  }

  public double averageDuration() throws IOException {
    int count = totalPlaytime();
    ArrayList<Track> b = tracks();
    int size = b.size();
    return (double) count / size;
  }

  public ArrayList<Track> tracksByArtist(String name) throws IOException {
    ArrayList<Track> b = tracks();
    ArrayList<Track> a = new ArrayList<>();
    for (int i = 0; i < b.size(); i++) {
      if (b.get(i).artist().equals(name)) {
        a.add(b.get(i));
      }
    }
    return a;
  }

  public boolean anyPlaysOver(int a) throws IOException {
    ArrayList<Track> b = tracks();
    for (int i = 0; i < b.size(); i++) {
      if (b.get(i).plays() > a) {
        return true;
      }
    }
    return false;
  }

  public int totalListeningTime() throws IOException {
    int count = 0;
    ArrayList<Track> b = tracks();
    for (int i = 0; i < b.size(); i++) {
      count += (b.get(i).plays() * b.get(i).duration());
    }
    return count;
  }

  public Track longestTrack() throws IOException {
    int playedMost = 0;
    int indexPlayedMost = -1;
    ArrayList<Track> b = tracks();
    for (int i = 0; i < b.size(); i++) {
      if (b.get(i).duration() > playedMost) {
        playedMost = b.get(i).duration();
        indexPlayedMost = i;
      }
    }
    return b.get(indexPlayedMost);
  }
}
