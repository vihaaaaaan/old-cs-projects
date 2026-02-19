import com.gigamonkeys.bhs.assignments.WordSearch2Helper;
import java.util.*;

public class Solver extends WordSearch2Helper {

  public boolean inBounds(int r, int c, String[][] a) {
    return r > -1 && r < a.length && c > -1 && c < a[0].length;
  }

  public boolean inGrid(String a, String[][]list){
    for(int i = 0; i<list.length-1; i++){
      for(int j = 0; j<list[i].length-1; i++){
        if(startingAt(a, list, i, j)){
          return true;
        }
      }
    }
    return false;
  }
}
