CREATE TABLE movies (
    dummy INT,                       -- campo ausiliario per chiavi composte
    id BIGINT PRIMARY KEY,           -- identificativo univoco del film
    name VARCHAR(255),               -- titolo del film
    date VARCHAR(255),               -- data di uscita
    tagline TEXT,                    -- slogan
    description TEXT,                -- descrizione
    minute FLOAT,                    -- durata in minuti
    rating FLOAT                     -- valutazione
);

CREATE TABLE actors (
    dummy INT,                       -- campo ausiliario per chiavi composte
    id BIGINT,                       -- id del film (movie id)
    name VARCHAR(255),               -- nome attore
    role VARCHAR(255),               -- ruolo dell'attore
    PRIMARY KEY (dummy, name),       -- chiave composta: permette più attori per film, ma non duplicati
    FOREIGN KEY (id) REFERENCES movies(id)
);

CREATE TABLE countries (
    id BIGINT,                       -- id del film (movie id)
    country VARCHAR(255),            -- paese di produzione
    PRIMARY KEY (country, id),
    FOREIGN KEY (id) REFERENCES movies(id)
);

CREATE TABLE crew (
    dummy INT,                       -- campo ausiliario per chiavi composte
    id BIGINT,                       -- id del film (movie id)
    role VARCHAR(255),               -- ruolo nella produzione
    name VARCHAR(255),               -- nome membro crew
    PRIMARY KEY (dummy, id),
    FOREIGN KEY (id) REFERENCES movies(id)
);

CREATE TABLE genres (
    id BIGINT,                       -- id del film (movie id)
    genre VARCHAR(255),              -- genere del film
    PRIMARY KEY (genre, id),
    FOREIGN KEY (id) REFERENCES movies(id)
);

CREATE TABLE languages (
    dummy INT,                       -- campo ausiliario per chiavi composte
    id BIGINT,                       -- id del film (movie id)
    type VARCHAR(255),               -- tipo di lingua (originale, doppiaggio, ecc.)
    language VARCHAR(255),           -- lingua
    PRIMARY KEY (dummy, id),
    FOREIGN KEY (id) REFERENCES movies(id)
);

CREATE TABLE posters (
    dummy INT,                       -- campo ausiliario per chiavi composte
    id BIGINT,                       -- id del film (movie id)
    link TEXT,                       -- link al poster
    PRIMARY KEY (dummy, id),
    FOREIGN KEY (id) REFERENCES movies(id)
);

CREATE TABLE releases (
    dummy INT,                       -- campo ausiliario per chiavi composte
    id BIGINT,                       -- id del film (movie id)
    country VARCHAR(255),            -- paese di rilascio
    date DATE,                       -- data di rilascio
    type VARCHAR(255),               -- tipo di rilascio
    rating VARCHAR(50),              -- rating
    PRIMARY KEY (dummy, id),
    FOREIGN KEY (id) REFERENCES movies(id)
);

CREATE TABLE studios (
    id BIGINT,                       -- id del film (movie id)
    studio VARCHAR(255),             -- studio di produzione
    PRIMARY KEY (studio, id),
    FOREIGN KEY (id) REFERENCES movies(id)
);

CREATE TABLE themes (
    id BIGINT,                       -- id del film (movie id)
    theme TEXT,                      -- tema del film
    PRIMARY KEY (theme, id),
    FOREIGN KEY (id) REFERENCES movies(id)
);

CREATE TABLE oscars (                    
    id BIGINT PRIMARY KEY,                      
    year_film INTEGER ,
    year_ceremony INTEGER,
    ceremony INTEGER ,
    category TEXT ,
    name TEXT,
    film VARCHAR(255) ,
    winner BOOLEAN 
);