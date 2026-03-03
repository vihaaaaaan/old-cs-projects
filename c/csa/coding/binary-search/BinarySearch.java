public class BinarySearch {

  public int search(int[] list, int target) {
    boolean targetFound = false;
    int high = list.length;
    int low = 0;
    while (!targetFound) {
      if (high == low) {
        return -1;
      }
      if ((((high - low) / 2) + low) == target) {
        return (((high - low) / 2) + low);
      }
      if ((((high - low) / 2) + low) < target) {
        low = (((high - low) / 2) + low);
      } else {
        high = (((high - low) / 2) + low);
      }
    }
  }
}
