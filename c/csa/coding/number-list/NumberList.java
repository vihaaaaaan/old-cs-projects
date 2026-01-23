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
    if(size==numbers.length){
      int[] numbers1 = new int[numbers.length*2];
      for(int i = 0; i++; i<numbers.length){
        numbers1[i]=numbers[i];
      }
      numbers=numbers1;
    }
    numbers[size]=x;
    size++;
  }
  

}