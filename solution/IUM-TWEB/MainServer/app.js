var createError = require('http-errors');
var express = require('express');
var path = require('path');
var cookieParser = require('cookie-parser');
var logger = require('morgan');
const mongoose = require('mongoose');
const PORT = 3000; // Porta del server
const hbs = require('hbs');
hbs.registerHelper('encodeURIComponent', encodeURIComponent);
const swaggerUi = require('swagger-ui-express');
const swaggerDocument = require('../../../swagger_docs/swagger.json');

var app = express();
const http = require('http').createServer(app); // crea il server HTTP
const io = require('socket.io')(http); // attacca socket.io al server

hbs.registerPartials(__dirname + '/public/Partials');

var indexRouter = require('./routes/index');
var actorsRouter = require('./routes/actors'); // Router per actors
var filmsRouter = require('./routes/films'); // Router per films
var oscarsRouter = require('./routes/oscars'); // Router per oscars
var crewsRouter = require('./routes/crews'); // Router per crews
var chatRouter = require('./routes/chat'); // Router per chat
var searchRouter = require('./routes/search'); // Router per search


// Helper per Handlebars
hbs.registerHelper('eq', (a, b) => a === b);
hbs.registerHelper('gt', (a, b) => a > b);
hbs.registerHelper('lt', (a, b) => a < b);
hbs.registerHelper('subtract', (a, b) => a - b);
hbs.registerHelper('add', (a, b) => a + b);
hbs.registerHelper('isNaN', a => isNaN(a));
hbs.registerHelper('not', a => !a);
hbs.registerHelper('or', (a, b) => a || b);
hbs.registerHelper('range', (start, end) => {
  const range = [];
  for (let i = start; i <= end; i++) {
    range.push(i);
  }
  return range;
});
hbs.registerHelper('int', function(value) {
    return parseInt(value, 10);
});
hbs.registerHelper('increment', function(value) {
  return parseInt(value) + 1;
});
hbs.registerHelper('decrement', function(value) {
  return Math.max(0, parseInt(value) - 1);
});
hbs.registerHelper('and', function(a, b) {
  return a && b;
});

// Configurazione del motore di template
app.set('views', path.join(__dirname, 'views'));
app.set('view engine', 'hbs');

// Middleware
app.use(logger('dev'));
app.use(express.json());
app.use(express.urlencoded({ extended: false }));
app.use(cookieParser());
app.use(express.static(path.join(__dirname, 'public')));

// Routes
app.use('/', indexRouter);
app.use('/actors', actorsRouter); // Aggiungi il router per /actors
app.use('/films', filmsRouter); // Aggiungi il router per /films
app.use('/oscars', oscarsRouter); // Aggiungi il router per /oscars
app.use('/crews', crewsRouter); // Aggiungi il router per /crews
app.use('/chat', chatRouter); // Aggiungi il router per /chat
app.use('/search', searchRouter); // Aggiungi il router per /search
app.use('/api-docs', swaggerUi.serve, swaggerUi.setup(swaggerDocument));

// Catch 404 e forward a error handler
app.use(function(req, res, next) {
  next(createError(404));
});

// Error handler
app.use(function(err, req, res, next) {
  res.locals.message = err.message;
  res.locals.error = req.app.get('env') === 'development' ? err : {};
  res.status(err.status || 500);
  res.render('error');
});

// Gestione eventi socket.io

const rooms = {}; // { roomName: Set([user1, user2, ...]) }


io.on('connection', (socket) => {
    socket.on('get rooms', () => {
        socket.emit('rooms list', Object.keys(rooms));
    });

    socket.on('create or join', (room, userObj) => {
        socket.join(room);
        socket.room = room;
        socket.userObj = userObj; // Salva oggetto utente

        if (!rooms[room]) rooms[room] = new Set();
        rooms[room].add(userObj.name);

        io.emit('rooms list', Object.keys(rooms));
        socket.emit('joined', room, userObj);
        socket.to(room).emit('joined', room, userObj);
    });

    socket.on('chat', (room, userObj, message) => {
        io.to(room).emit('chat', room, userObj, message);
    });

    socket.on('disconnect', () => {
        const room = socket.room;
        const userObj = socket.userObj;
        if (room && rooms[room] && userObj) {
            rooms[room].delete(userObj.name);
            if (rooms[room].size === 0) {
                delete rooms[room];
            }
            io.emit('rooms list', Object.keys(rooms));
        }
    });
});

// Avvio del server
http.listen(PORT, () => {
  console.log(`[MainServer] Server in esecuzione su http://localhost:${PORT}`);
});

module.exports = app;