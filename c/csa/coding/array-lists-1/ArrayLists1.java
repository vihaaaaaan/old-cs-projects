import java.util.ArrayList;

public class ArrayLists1 {
  public int sum (ArrayList<Integer> a){
    int sum = 0;
    for (int num: a){
      sum+=num;
    }
    return sum;
  }
  public int countPigs(<ArrayList<String> a){
    int sum = 0;
    for(String t:a){
      if(t.equals("pig")){
        sum++;
      }
    }
    return sum;
  }
}
