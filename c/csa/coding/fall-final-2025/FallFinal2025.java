public class FallFinal2025 {

  /*
   * Returns true if its argument is a single-character string and a vowel.
   */
  public boolean isVowel(String s) {
    return s.length() == 1 && "aeiou".indexOf(s.toLowerCase()) != -1;
  }
  public double midpoint (double a, double b) {
    return (Math.abs(a-b)/2)+a;
  }

}
