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
    for(int i = a.size()-1; i>=0; i--){
      if(a.get(i).equals("good")||a.get(i).equals("bad")){
        a.add(i, "really");
      }
    }
  }
  public ArrayList<Sale> dailySales(ArrayList<Sale> a, String dayName){
    ArrayList<Sale> objects = new ArrayList<>();
    for(int i =0; i<a.size(); i++){
      if(a.get(i).day().equals(dayName)){
        objects.add(a.get(i));
      }
    }
    return objects;
  }
  public double averageDailyUnits(ArrayList<Sale> a, String b){
    int count = 0;
    ArrayList<Sale> c = dailySales(a,b);
    for(int i = 0; i<c.size(); i++){
      count+=c.get(i).units();
    }
    return (double)count/c.size();
  }
  public Sale maxSale(ArrayList<Sale> a){
    int count = 0;
    int thing = 0;
    for(int i = 0; i<a.size(); i++){
      if((a.get(i).units()*a.get(i).unitPrice())>count){
        count = a.get(i).units()*a.get(i).unitPrice();
        thing=i;
      }
    }
    return a.get(thing);
  }
  public boolean anyOver(ArrayList<Sale> a, int b){
    for(int i = 0; i<a.size(); i++){
      if((a.get(i).units()*a.get(i).unitPrice())>b){
        return true;
      }
    }
    return false;
  }
}
