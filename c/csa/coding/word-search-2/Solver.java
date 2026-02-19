import com.gigamonkeys.bhs.assignments.WordSearch2Helper;
import java.util.*;

public class Solver extends WordSearch2Helper {

  public boolean inBounds(int r, int c, String[][] a) {
    return r > -1 && r < a.length && c > -1 && c < a[0].length;
  }
}
