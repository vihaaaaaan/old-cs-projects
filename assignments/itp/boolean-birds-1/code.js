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

const isFlobbyBird = (birdRed, spotted) => {
  return birdRed&&spotted
}

const isBloggyBird = (birdRed, spotted) => {
  return birdRed&&!spotted
}

const isFlibbleBird = (birdRed, spotted) => {
  return !birdRed&&spotted
}

const isGlobbyBird = (birdRed, spotted) => {
  return !birdRed&&!spotted
}

const eatsWorms = (birdRed, spotted) => {
  return birdRed||spotted
}

const eatsNuts = (birdRed, spotted) => {
  return birdRed||!spotted
}

const eatsFish = (birdRed, spotted) => {
  return spotted||!birdRed
}

const eatsMice = (birdRed, spotted) => {
  return !birdRed||!spotted
}