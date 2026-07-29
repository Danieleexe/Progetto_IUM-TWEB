const express = require('express');
const router = express.Router();
const axios = require('axios');

// Helpers per la paginazione (da usare in Handlebars)
function increment(val) {
    return Number(val) + 1;
}
function decrement(val) {
    return Math.max(Number(val) - 1, 0);
}

router.get('/', async (req, res) => {
    const page = parseInt(req.query.page) || 0;
    const size = parseInt(req.query.size) || 12; // Mostra 12 film per pagina
    const search = req.query.search || '';
    const sort = req.query.sort || '';
    const year = req.query.year || '';
    const genres = req.query.genres || '';
    const country = req.query.country || '';
    const studios = req.query.studios || '';
    const language = req.query.language || '';
    const rating = req.query.rating || '';
    const duration = req.query.duration || '';
    const order = req.query.order || '';
    const themes = req.query.themes || '';

    try {
        // Recupera i film con i filtri e la paginazione
        let apiUrl = `http://localhost:8080/api/movies?page=${page}&size=${size}`;
        if (search) apiUrl += `&search=${encodeURIComponent(search)}`;
        if (sort) apiUrl += `&sort=${encodeURIComponent(sort)}`;
        if (year) apiUrl += `&year=${encodeURIComponent(year)}`;
        if (genres) apiUrl += `&genre=${encodeURIComponent(genres)}`;
        if (country) apiUrl += `&country=${encodeURIComponent(country)}`;
        if (studios) apiUrl += `&studio=${encodeURIComponent(studios)}`;
        if (language) apiUrl += `&language=${encodeURIComponent(language)}`;
        if (rating) apiUrl += `&rating=${encodeURIComponent(rating)}`;
        if (duration) apiUrl += `&duration=${encodeURIComponent(duration)}`;
        if (order) apiUrl += `&order=${encodeURIComponent(order)}`;
        if (themes) apiUrl += `&theme=${encodeURIComponent(themes)}`;

        const moviesResponse = await axios.get(apiUrl);
        const movies = moviesResponse.data.content || moviesResponse.data; // Usa `content` per la paginazione
        const totalPages = moviesResponse.data.totalPages || 1;

        // Recupera i filtri (Paese, Lingua, Genere)
        const filtersResponse = await axios.get('http://localhost:8080/api/movies/filters');
        const filters = filtersResponse.data;

        // Renderizza la pagina con i dati
        res.render('films', {
            movies,
            page,
            size,
            totalPages,
            search,
            sort,
            year,
            genres,
            country,
            studios,
            language,
            rating,
            duration,
            order,
            themes,
            filters,
            increment,
            decrement,
            activeSection: 'films',
        });
    } catch (error) {
        console.error('Errore nel recupero dei film o dei filtri:', error.message);
        res.status(500).send('Errore nel recupero dei film o dei filtri');
    }
});

// Endpoint per ottenere gli attori di un film 
router.get('/actors/:movieId', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/actors/by-movie?movieId=${req.params.movieId}`);
        res.json(response.data);
    } catch (error) {
        res.status(500).json({ error: 'Errore nel recupero degli attori' });
    }
});

// Endpoint per ottenere i crew di un film
router.get('/crews/:movieId', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/crews/by-movie?movieId=${req.params.movieId}`);
        res.json(response.data);
    } catch (error) {
        res.status(500).json({ error: 'Errore nel recupero dei crew' });
    }
});

// Endpoint per ottenere i countries di un film
router.get('/countries/:movieId', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/countries/by-movie?movieId=${req.params.movieId}`);
        res.json(response.data);
    } catch (error) {
        res.status(500).json({ error: 'Errore nel recupero dei countries' });
    }
});

// Endpoint per ottenere i posters di un film
router.get('/posters/:movieId', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/posters/by-movie?movieId=${req.params.movieId}`);
        res.json(response.data);
    } catch (error) {
        res.status(500).json({ error: 'Errore nel recupero dei posters' });
    }
});

// Endpoint per ottenere i generi di un film
router.get('/genres/:movieId', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/genres/by-movie?movieId=${req.params.movieId}`);
        res.json(response.data);
    } catch (error) {
        res.status(500).json({ error: 'Errore nel recupero dei generi' });
    }
});

// Endpoint per ottenere le lingue di un film
router.get('/languages/:movieId', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/languages/by-movie?movieId=${req.params.movieId}`);
        res.json(response.data);
    } catch (error) {
        res.status(500).json({ error: 'Errore nel recupero delle lingue' });
    }
});

// Endpoint per ottenere i releases di un film
router.get('/releases/:movieId', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/releases/by-movie?movieId=${req.params.movieId}`);
        res.json(response.data);
    } catch (error) {
        res.status(500).json({ error: 'Errore nel recupero dei releases' });
    }
});

// Endpoint per ottenere gli studios di un film
router.get('/studios/:movieId', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/studios/by-movie?movieId=${req.params.movieId}`);
        res.json(response.data);
    } catch (error) {
        res.status(500).json({ error: 'Errore nel recupero degli studios' });
    }
});

// Endpoint per ottenere i themes di un film
router.get('/themes/:movieId', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/themes/by-movie?movieId=${req.params.movieId}`);
        res.json(response.data);
    } catch (error) {
        res.status(500).json({ error: 'Errore nel recupero dei themes' });
    }
});

router.get('/:id', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/movies/${req.params.id}`);
        const movie = response.data;
        res.render('film-details', { movie, activeSection: 'films' });
    } catch (error) {
        res.status(500).send('Errore nel recupero dei dettagli del film');
    }
});

router.get('/rottentomatoes/:movieTitle', async (req, res) => {
    try {
        const movieTitle = req.params.movieTitle;
        // Richiesta al server secondario
        const response = await axios.get(`http://localhost:4000/rottentomatoes/${encodeURIComponent(movieTitle)}`);
        res.json(response.data);
    } catch (error) {
        console.error(error);
        res.status(500).json({ error: 'Errore nel recupero delle recensioni Rotten Tomatoes dal server secondario' });
    }
});

router.post('/rottentomatoes', async (req, res) => {
    try {
        const response = await axios.post('http://localhost:4000/rottentomatoes', req.body);
        res.json({ success: true, ...response.data });
    } catch (error) {
        res.json({ success: false, error: error.message });
    }
});

module.exports = router;