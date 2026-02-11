import java.util.ArrayList;

public class ArrayLists2 {
public ArrayList<Integer> lengths (ArrayList<String> a){
  ArrayList<Integer> numbers = new ArrayList<>();
  int count = 0;
  for(int i = 0; i< a.size(); i++){
    count= a.get(i).length();
    numbers.add(count);
    
  }
  return numbers;
}
}
