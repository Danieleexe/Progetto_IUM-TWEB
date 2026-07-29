const express = require('express');
const router = express.Router();
const RottenTomatoesReview = require('../../../models/rottentomatoes');

// GET /rottentomatoes/:movieTitle
router.get('/rottentomatoes/:movieTitle', async (req, res) => {
    try {
        const movieTitle = req.params.movieTitle;
        console.log(movieTitle);

        const reviews = await RottenTomatoesReview.find({ movie_title: movieTitle });
        res.json(reviews);
    } catch (error) {
        console.error(error);
        res.status(500).json({ error: 'Errore nel recupero delle recensioni Rotten Tomatoes' });
    }
});

router.post('/rottentomatoes', async (req, res) => {
    try {
        const {
            rotten_tomatoes_link,
            movie_title,
            critic_name,
            top_critic,
            publisher_name,
            review_type,
            review_score,
            review_content
        } = req.body;
        const review = new RottenTomatoesReview({
            rotten_tomatoes_link: rotten_tomatoes_link || "",
            movie_title,
            critic_name,
            top_critic,
            publisher_name: publisher_name || "Cineflux",
            review_type,
            review_score,
            review_content,
            review_date: new Date()
        });
        await review.save();
        res.json({ success: true });
    } catch (error) {
        res.json({ success: false, error: error.message });
    }
});

module.exports = router;