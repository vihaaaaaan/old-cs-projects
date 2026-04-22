import com.gigamonkeys.bhs.assignments.reference.Student;

public class SeatingSwap {

  public void swapStudents(Student[][] ary) {
    int[] nums = new int[(ary.length * ary[0].length) / 2];
    for (int d = 0; d < nums.length; d++) {
      nums[d] = -1;
    }
    int b = 0;
    int pairNumber = 0;
    for (int i = 0; i < ary.length; i++) {
      for (int j = 0; j < ary[i].length; j++) {
        pairNumber = ary[i][j].getPairNumber();
        for (int r = 0; r < ary.length; r++) {
          for (int c = 0; c < ary[r].length; c++) {
            if (
              ary[r][c].getPairNumber() == pairNumber &&
              (!alreadyFound(nums, ary[r][c].getPairNumber())) &&
              (ary[r][c] != ary[i][j])
            ) {
              swap(ary, i, j, r, c);
              nums[b] = ary[r][c].getPairNumber();
              b++;
            }
          }
        }
      }
    }
  }

  public boolean alreadyFound(int[] nums, int target) {
    for (int i = 0; i < nums.length; i++) {
      if (nums[i] == target) {
        return true;
      }
    }
    return false;
  }

  public void swap(Student[][] ary, int r, int c, int r1, int c1) {
    Student temp = ary[r][c];
    ary[r][c] = ary[r1][c1];
    ary[r1][c1] = temp;
  }
}
