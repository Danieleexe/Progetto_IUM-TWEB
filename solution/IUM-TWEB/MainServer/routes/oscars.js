const express = require('express');
const router = express.Router();
const axios = require('axios');

// Helpers per la paginazione (da usare in Handlebars)
function increment(val) { return Number(val) + 1; }
function decrement(val) { return Math.max(Number(val) - 1, 0); }

router.get('/', async (req, res) => {
    const page = parseInt(req.query.page) || 0;
    const size = parseInt(req.query.size) || 30;
    const yearFilm = req.query.yearFilm || '';
    const actorName = req.query.actorName || '';
    const movieName = req.query.movieName || '';
    const category = req.query.category || '';
    const winner = req.query.winner || '';
    const sort = req.query.sort || '';

    let apiUrl = `http://localhost:8080/api/oscars?page=${page}&size=${size}`;
    if (yearFilm) apiUrl += `&yearFilm=${encodeURIComponent(yearFilm)}`;
    if (actorName) apiUrl += `&actorName=${encodeURIComponent(actorName)}`;
    if (movieName) apiUrl += `&movieName=${encodeURIComponent(movieName)}`;
    if (category) apiUrl += `&category=${encodeURIComponent(category)}`;
    if (winner) apiUrl += `&winner=${encodeURIComponent(winner)}`;
    if (sort) apiUrl += `&sort=${encodeURIComponent(sort)}`;

    try {
        // Recupera le categorie per il dropdown
        const categoriesRes = await axios.get('http://localhost:8080/api/oscars/categories');
        const categories = categoriesRes.data;

        const response = await axios.get(apiUrl);
        let oscars = response.data.oscars || [];
        oscars = oscars.map(oscar => ({
            ...oscar,
            id: oscar.id
        }));
        const totalPages = response.data.totalPages || 1;

        res.render('oscars', { 
            oscars, 
            page, 
            size,
            totalPages,
            yearFilm,
            actorName,
            movieName,
            category,
            winner,
            sort,
            categories,
            sortOptions: [
                { value: 'yearFilm_asc', label: 'Anno crescente' },
                { value: 'yearFilm_desc', label: 'Anno decrescente' }
            ], 
            increment, 
            decrement,
            activeSection: 'oscars'
        });
    } catch (error) {
        res.status(500).send('Errore nel recupero degli Oscar');
    }
});

// Route per la pagina dettaglio Oscar
router.get('/:id', async (req, res) => {
    const id = req.params.id;
    try {
        const response = await axios.get(`http://localhost:8080/api/oscars/${id}`);
        const oscar = response.data;

        res.render('oscars-details', { oscar, activeSection: 'oscars' });
    } catch (error) {
        res.status(500).send('Errore nel recupero del dettaglio Oscar');
    }
});

// Endpoint per il dropdown delle categorie (proxy verso Java API)
router.get('/categories', async (req, res) => {
    try {
        const response = await axios.get('http://localhost:8080/api/oscars/categories');
        res.json(response.data);
    } catch (error) {
        res.status(500).send('Errore nel recupero delle categorie');
    }
});

module.exports = router;