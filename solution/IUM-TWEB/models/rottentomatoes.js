const mongoose = require('mongoose');

const rottenTomatoesSchema = new mongoose.Schema({
  rotten_tomatoes_link: String, // Link al film su Rotten Tomatoes
  movie_title: String, // Titolo del film
  critic_name: String, // Nome del critico
  top_critic: Boolean, // Se il critico è un top critic
  publisher_name: String, // Nome del publisher
  review_type: String, // Tipo di recensione (es. Fresh/Rotten)
  review_score: Number, // Punteggio della recensione
  review_date: Date, // Data della recensione
  review_content: String // Contenuto della recensione
});

const RottenTomatoesReview = mongoose.model('rotten_tomatoes', rottenTomatoesSchema);

module.exports = RottenTomatoesReview;