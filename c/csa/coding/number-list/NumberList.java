public class NumberList{
  private int[] numbers;
  private int size;
  public NumberList(int x){
    numbers= new int[x];
  }
  public int size(){
    return size;
  }
  public void add(int x){
    numbers[size]=x;
    size++;
  }

}