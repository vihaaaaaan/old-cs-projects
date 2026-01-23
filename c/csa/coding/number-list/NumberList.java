public class NumberList {

  private int[] numbers;
  private int size;

  public NumberList(int x) {
    numbers = new int[x];
  }

  public int size() {
    return size;
  }

  public void add(int x) {
    if (size == numbers.length) {
      int[] numbers1 = new int[numbers.length * 2];
      for (int i = 0; i < numbers.length; i++) {
        numbers1[i] = numbers[i];
      }
      numbers = numbers1;
    }
    numbers[size] = x;
    size++;
  }

  public int get(int x) {
    if (x < size && x > -1) {
      return numbers[x];
    } else {
      throw new IndexOutOfBoundsException(x);
    }
  }

  public int removeLast() {
    if (size > 0) {
      size--;
      return numbers[size];
    } else {
      throw new IndexOutOfBoundsException();
    }
  }

  public int sum (){
    int count = 0;
    for(int i = 0; i<numbers.length; i++){
      count+=numbers[i];
    }
    return count;
  }
}
