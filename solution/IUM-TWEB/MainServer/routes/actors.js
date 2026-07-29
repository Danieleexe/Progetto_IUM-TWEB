const express = require('express');
const router = express.Router();
const axios = require('axios');

function increment(val) { return Number(val) + 1; }
function decrement(val) { return Math.max(Number(val) - 1, 0); }

// GET /actors?page=0&size=10
router.get('/', async (req, res) => {
    const page = parseInt(req.query.page) || 0;
    const size = parseInt(req.query.size) || 10;
    const search = req.query.search || '';
    const role = req.query.role || '';
    const movieName = req.query.movieName || '';
    const sort = req.query.sort || '';

    let apiUrl = `http://localhost:8080/api/actors/filter?page=${page}&size=${size}`;
    if (search) apiUrl += `&name=${encodeURIComponent(search)}`;
    if (role) apiUrl += `&role=${encodeURIComponent(role)}`;
    if (movieName) apiUrl += `&movieName=${encodeURIComponent(movieName)}`;
    if (sort) apiUrl += `&sort=${encodeURIComponent(sort)}`;

    try {
        const response = await axios.get(apiUrl);
        let actors = response.data.actors || response.data;
        let totalPages = response.data.totalPages || 1;
        res.render('actors', { 
            actors, 
            page, 
            size,
            totalPages,
            search,
            role,
            movieName,
            sort,
            sortOptions: [
                { value: 'id_asc', label: 'ID Ascendente' },
                { value: 'id_desc', label: 'ID Discendente' }
            ],
            increment,
            decrement,
            activeSection: 'actors'
        });
    } catch (error) {
        res.status(500).send('Errore nel recupero degli attori');
    }
});

// Route per la pagina dettaglio attore

router.get('/by-name/:name', async (req, res) => {
    try {
        console.log('Richiesta dettaglio attore per nome:', req.params.name);
        const response = await axios.get(`http://localhost:8080/api/actors/by-name/${encodeURIComponent(req.params.name)}`);
        let actorRoles = response.data;

        // Per ogni ruolo, recupera il nome del film
        actorRoles = await Promise.all(actorRoles.map(async ruolo => {
            let filmName = 'Sconosciuto';
            try {
                const filmRes = await axios.get(`http://localhost:8080/api/movies/${ruolo.id}`);
                filmName = filmRes.data.name;
            } catch (e) {
                // filmName resta 'Sconosciuto'
            }
            return { ...ruolo, filmName };
        }));

        res.render('actors-details', { actor: actorRoles, activeSection: 'actors' });
    } catch (error) {
        console.error('Errore nel dettaglio attore:', error);
        res.status(404).send('Attore non trovato');
    }
});

module.exports = router;