/*
 * Trivial web server that serves the contents of the public/ directory.
 */

import express from 'express';
import process from 'process';

const port = process.env.HTTP_PORCH ?? 3000;

const app = express();

app.use(express.static('public'));

app.listen(port, function () {
  console.log(`http://localhost:${this.address().port}`);
});
