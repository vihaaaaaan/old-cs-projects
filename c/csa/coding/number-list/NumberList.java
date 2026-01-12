public class NumberList {

  private int[] numbers;
  private int size = 0;

  public NumberList(int x) {
    numbers = new int[x];
  }
  public int size(){
    return size;
  }
  public void add(int x){
    numbers[size]=x;
    size++;
    if(size==numbers.length) {
      int[] numbers2 = new int[numbers.length * 2];
    }
  }

}
