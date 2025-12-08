/*
 * Important facts about the birds of Booleana.
 *
 * Coloration and markings:
 *
 *   - Flobby Birds and Bloggy Birds are red.
 *   - Flibble Birds and Globby Birds are not red.
 *   - Flobby Birds and Flibble Birds are spotted.
 *   - Bloggy Birds and Globby Birds are not spotted.
 *
 * Diet:
 *
 *   - Flobby Birds eat fish, nuts, and worms.
 *   - Bloggy Birds eat mice, nuts, and worms.
 *   - Flibble Birds eat fish, mice, and worms.
 *   - Globby Birds eat fish, mice, and nuts.
 *
 */

public class BooleanBirds {

public boolean isFlobbyBird(boolean a, boolean b) {
  return a&&b;
}
public boolean isBloggyBird(boolean a, boolean b) {
  return a&&!b;
}
public boolean isFlibbleBird(boolean r, boolean s) {
  return !r&&s;
}
public boolean isGlobbyBird(boolean r, boolean s) {
  return !r&&!s;
}
public boolean eatsWorms(boolean r, boolean s) {
  return !isGlobbyBird(r,s);
}
public boolean eatsNuts(boolean r, boolean s) {
  return !isFlibbleBird(r,s);
}
public boolean eatsFish(boolean r, boolean s) {
  return !isBloggyBird(r,s);
}
public boolean eatsMice(boolean r, boolean s) {
  return !isFlobbyBird(r,s);
}
}
