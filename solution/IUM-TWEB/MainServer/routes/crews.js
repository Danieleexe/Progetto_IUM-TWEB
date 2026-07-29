const express = require('express');
const router = express.Router();
const axios = require('axios');


router.get('/', async (req, res) => {
    const page = parseInt(req.query.page) || 0;
    const size = parseInt(req.query.size) || 30;
    const search = req.query.search || '';
    const role = req.query.role || '';
    const movieName = req.query.movieName || '';
    const sort = req.query.sort || '';

    let apiUrl = `http://localhost:8080/api/crews/filter?page=${page}&size=${size}`;
    if (search) apiUrl += `&name=${encodeURIComponent(search)}`;
    if (role) apiUrl += `&role=${encodeURIComponent(role)}`;
    if (movieName) apiUrl += `&movieName=${encodeURIComponent(movieName)}`;
    if (sort) apiUrl += `&sort=${encodeURIComponent(sort)}`;

    try {
        const response = await axios.get(apiUrl);
        const crews = response.data.crews || response.data;
        const totalPages = response.data.totalPages || 1;

        res.render('crews', {
    crews,
    page,
    size,
    totalPages,
    search,
    role,
    movieName,
    sort,
    increment: (val) => Number(val) + 1,
    decrement: (val) => Math.max(Number(val) - 1, 0),
    activeSection: 'crews'
});
    } catch (error) {
        res.status(500).send('Errore nel recupero dei dati delle crew');
    }
});

// Route per la pagina dettaglio crew per nome
router.get('/by-name/:name', async (req, res) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/crews/by-name/${encodeURIComponent(req.params.name)}`);
        let crewRoles = response.data;

        // Recupera il nome del film per ogni ruolo
        crewRoles = await Promise.all(crewRoles.map(async role => {
            try {
                const filmRes = await axios.get(`http://localhost:8080/api/movies/${role.id}`);
                return { ...role, filmName: filmRes.data.name };
            } catch {
                return { ...role, filmName: 'Sconosciuto' };
            }
        }));

        res.render('crews-details', { crewRoles, activeSection: 'crews' });
    } catch (error) {
        res.status(404).send('Membro crew non trovato');
    }
});

router.get('/roles', async (req, res) => {
    try {
        const response = await axios.get('http://localhost:8080/api/crews/roles');
        res.json(response.data);
    } catch (error) {
        console.error('Errore nel recupero dei ruoli:', error.message);
        res.status(500).send('Errore nel recupero dei ruoli');
    }
});

module.exports = router;