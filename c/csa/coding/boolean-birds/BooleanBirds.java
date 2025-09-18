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
 public boolean isFlobbyBird (boolean r, boolean sp) {
  return r&&sp;
 }
  public boolean isBloggyBird (boolean r, boolean sp) {
  return r&&!sp;
 }
  public boolean isFlibbleBird (boolean r, boolean sp) {
  return !r&&sp;
 }
public boolean isGlobbyBird (boolean r, boolean sp) {
  return !r&&!sp;
 }
public boolean eatsWorms (boolean r, boolean sp) {
  return !(!r&&!sp);
 }
 public boolean eatsNuts (boolean r, boolean sp) {
  return !(!r&&sp);
 }
 public boolean eatsFish (boolean r, boolean sp) {
  return !(r&&!sp);
 }
public boolean eatsMice (boolean r, boolean sp) {
  return !(r&&sp);
 }



}
