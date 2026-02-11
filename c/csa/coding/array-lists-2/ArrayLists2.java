import java.util.ArrayList;
import com.gigamonkeys.bhs.assignments.Sale;

public class ArrayLists2 {

  public ArrayList<Integer> lengths(ArrayList<String> a) {
    ArrayList<Integer> numbers = new ArrayList<>();
    int count = 0;
    for (int i = 0; i < a.size(); i++) {
      count = a.get(i).length();
      numbers.add(count);
    }
    return numbers;
  }
  public void really(ArrayList<String> a){
    for(int i =1; i<a.size(); i++){
      if(a.get(i).equals("good")||a.get(i).equals("bad")){
        a.add(i-1, "really");
      }
    }
  }
}
