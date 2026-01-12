public class NumberList {

  private int[] numbers;
  private int size = 0;

  public NumberList(int x) {
    numbers = new int[x];
  }

  public int size() {
    return size;
  }

  public void add(int x) {
    if (size == numbers.length-1) {
      int[] numbers2 = new int[numbers.length * 2];
      for (int i = 0; i < numbers.length; i++) {
        numbers2[i] = numbers[i];
      }
      numbers2[size] = x;
      size++;
    } else {
      numbers[size] = x;
      size++;
    }
  }
}
