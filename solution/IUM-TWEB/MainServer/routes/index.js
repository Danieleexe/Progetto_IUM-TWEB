var express = require('express');
var router = express.Router();
const axios = require('axios'); // Importa Axios per comunicare con il server secondario

/* GET home page. */
router.get('/', async function(req, res, next) {
  try {
    const [topRatedRes, upcomingRes, topItalianRes] = await Promise.all([
      axios.get('http://localhost:8080/api/movies/top-rated'),
      axios.get('http://localhost:8080/api/movies/upcoming'),
      axios.get('http://localhost:8080/api/movies/top-italian')
    ]);
    res.render('index', {
      title: 'CineFlux',
      topRated: topRatedRes.data,
      upcoming: upcomingRes.data,
      topItalian: topItalianRes.data,
      activeSection: 'home'
    });
  } catch (error) {
    next(error);
  }
});

module.exports = router;