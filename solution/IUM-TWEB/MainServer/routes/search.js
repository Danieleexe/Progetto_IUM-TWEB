const express = require('express');
const router = express.Router();
const axios = require('axios');

router.get('/', async (req, res) => {
    const q = req.query.q || '';
    const page = parseInt(req.query.page) || 0;
    const size = parseInt(req.query.size) || 5;

    try {
        // Chiamate parallele alle nuove API di ricerca
        const [
            films, actors, crews, oscars, filters,
            matchedCountries, matchedStudios, matchedGenres, matchedThemes
        ] = await Promise.all([
            axios.get(`http://localhost:8080/api/movies?page=${page}&size=${size}&search=${encodeURIComponent(q)}`),
            axios.get(`http://localhost:8080/api/actors?page=${page}&size=${size}&search=${encodeURIComponent(q)}`),
            axios.get(`http://localhost:8080/api/crews?page=${page}&size=${size}&search=${encodeURIComponent(q)}`),
            axios.get(`http://localhost:8080/api/oscars?page=${page}&size=${size}&search=${encodeURIComponent(q)}`),
            axios.get('http://localhost:8080/api/movies/filters'),
            q ? axios.get(`http://localhost:8080/api/countries/search?q=${encodeURIComponent(q)}`) : { data: [] },
            q ? axios.get(`http://localhost:8080/api/studios/search?q=${encodeURIComponent(q)}`) : { data: [] },
            q ? axios.get(`http://localhost:8080/api/genres/search?q=${encodeURIComponent(q)}`) : { data: [] },
            q ? axios.get(`http://localhost:8080/api/themes/search?q=${encodeURIComponent(q)}`) : { data: [] }
        ]);

        // Lingue e anni possono essere filtrati localmente
        const match = (arr, q) => arr.filter(v => v && v.toLowerCase().includes(q.toLowerCase()));
        const matchedLanguages = q ? match(filters.data.languages, q) : [];

        // Anni: estrai dagli anni dei film trovati
        let matchedYears = [];
        if (q && films.data && films.data.content) {
            const yearsSet = new Set();
            films.data.content.forEach(f => {
                if (f.date && f.date.startsWith(q)) yearsSet.add(f.date.substring(0, 4));
            });
            matchedYears = Array.from(yearsSet);
        }

        res.render('search', {
            q,
            films: films.data.content || films.data,
            actors: actors.data,
            crews: crews.data.crews || crews.data,
            oscars: oscars.data.oscars || oscars.data,
            matchedCountries: matchedCountries.data,
            matchedLanguages,
            matchedGenres: matchedGenres.data,
            matchedStudios: matchedStudios.data,
            matchedThemes: matchedThemes.data,
            matchedYears,
            page,
            size,
            activeSection: 'search'
        });
    } catch (error) {
        res.status(500).send('Errore nella ricerca globale');
    }
});

module.exports = router;