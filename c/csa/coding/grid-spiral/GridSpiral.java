public class GridSpiral {

  public String collectSpiral(String[][] a) {
    String b = "";
    for (int i = 0; i < 4; i++) {
      for (int z = i; z < a[0].length - i ; z++) {
        b += a[i][z];
      }
      // for (int g = i; g < a.length - i - 1; g++) {
      //   b += a[g][i];
      // }
      // for (int y = a[0].length - i - 1; y >= i; y--) {
      //   b += a[i][y];
      // }
      // for (int x = a.length - i - 1; x >= i; x--) {
      //   b += a[x][i];
      // }
    }
    return b;
  }
}

