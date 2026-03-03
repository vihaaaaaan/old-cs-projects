public class BinarySearch {

  public int search(int[] list, int target) {
    boolean targetFound = false;
    int high = list.length;
    int low = 0;
    while (low < high) {
      int guess = (((high - low) / 2) + low);
      if (list[guess] == target) {
        return guess;
      } else if (list[guess] < target) {
        low = guess + 1;
      } else {
        high = guess;
      }
    }
    return -1;
  }
}
