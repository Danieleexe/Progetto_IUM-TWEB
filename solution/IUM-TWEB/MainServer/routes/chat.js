const express = require('express');
const router = express.Router();
const axios = require('axios');


router.get('/', function(req, res, next) {
  
  try{
  res.render('chat', { title: 'Chat room', activeSection: 'chat' });
  }
  catch (error) {
    console.error(error);
    res.status(500).send('Errore nel recupero della chat');
  }
});

module.exports = router;