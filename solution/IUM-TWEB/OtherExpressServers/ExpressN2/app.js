const express = require('express');
const mongoose = require('mongoose');
const app = express();
const PORT = 4000; // Porta del server secondario

// Middleware per il parsing del JSON
app.use(express.json()); // <-- DEVE VENIRE PRIMA DELLE ROUTE

// Rotte
const rottenRouter = require('./routes/Rotten');


// Connessione a MongoDB
mongoose.connect('mongodb://localhost:27017/mongodb_database', {
  useNewUrlParser: true,
  useUnifiedTopology: true
}).then(() => {
  console.log('[SecondaryServer] Connesso a MongoDB!');
}).catch(err => {
  console.error('[SecondaryServer] Errore di connessione a MongoDB:', err);
});

app.use('/', rottenRouter);


app.listen(PORT, () => {
  console.log(`[SecondaryServer] In esecuzione su http://localhost:${PORT}`);
});