public class RomanNumerals {

  public static final int[] ROMAN_VALUES = { 1, 5, 10, 50, 100, 500, 1000 };
  public static final String ROMAN_DIGITS = "IVXLCDM";

  public boolean hasRomanDigit(int a) {
    for (int i = 0; i < ROMAN_VALUES.length; i++) {
      if (a == ROMAN_VALUES[i]) {
        return true;
      }
    }
    return false;
  }

  public int fromRomanDigit(String a) {
    return ROMAN_VALUES[ROMAN_DIGITS.indexOf(a)];
  }

  public String toRomanDigit(int a) {
    for (int i = 0; i < ROMAN_VALUES.length; i++) {
      if (ROMAN_VALUES[i] == a) {
        return ROMAN_DIGITS.substring(i, i + 1);
      }
    }
    return "not found";
  }

  public 
}
