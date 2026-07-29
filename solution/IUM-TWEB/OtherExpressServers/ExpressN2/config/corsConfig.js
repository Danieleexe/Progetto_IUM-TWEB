// filepath: OtherServer/config/corsConfig.js
const corsOptions = {
    origin: 'http://localhost:3000', // Permetti richieste dal MainServer
    methods: 'GET,POST',
    allowedHeaders: 'Content-Type',
};

module.exports = corsOptions;