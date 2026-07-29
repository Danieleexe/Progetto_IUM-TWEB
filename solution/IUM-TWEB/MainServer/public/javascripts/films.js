document.addEventListener('DOMContentLoaded', function() {
    // Carica i poster per ogni film appena la pagina è pronta
    document.querySelectorAll('.poster-container').forEach(function(container) {
        const movieId = container.id.replace('poster-container-', '');
        fetch(`/films/posters/${movieId}`)
            .then(res => res.json())
            .then(data => {
                if (data.length > 0 && data[0].link) {
                    // Crea una nuova immagine
                    const img = new Image();
                    img.src = data[0].link;
                    img.className = "card-img-top img-fluid";
                    img.alt = "Poster";
                    img.style.maxHeight = "400px";
                    img.style.objectFit = "contain";
                    // Se il caricamento va a buon fine, sostituisci la fallback
                    img.onload = function() {
                        container.innerHTML = "";
                        container.appendChild(img);
                    };
                    // Se fallisce, NON fare nulla: la fallback rimane
                }
            })
            .catch(() => {});
    });
    // ...existing code...

    document.addEventListener('submit', function(e) {
        if (e.target && e.target.id === 'add-review-form') {
            e.preventDefault();
            const form = e.target;
            const movieTitle = form.getAttribute('data-movie-title');
            const formData = new FormData(form);
            const data = {
                rotten_tomatoes_link: "",
                movie_title: movieTitle,
                critic_name: formData.get('critic_name'),
                top_critic: formData.get('top_critic') === "true",
                publisher_name: "Cineflux",
                review_type: formData.get('review_type'),
                review_score: formData.get('review_score') ? Number(formData.get('review_score')) : undefined,
                review_content: formData.get('review_content'),
                // review_date non va inviato: sarà messo dal backend come data attuale
            };
            fetch('/films/rottentomatoes', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(data)
            })
            .then(res => res.json())
            .then(result => {
                if (result.success) {
                    form.reset();
                    document.getElementById('review-form-msg').innerText = 'Recensione aggiunta!';
                    // Ricarica le recensioni
                    const movieId = document.querySelector('[data-movie-id]')?.getAttribute('data-movie-id');
                    if (movieId) {
                        const reviewsDiv = document.querySelector('.rottentomatoes-list[data-movie-title]');
                        if (reviewsDiv) {
                            reviewsDiv.innerHTML = '<div class="col-12 text-center loading-reviews">Caricamento recensioni...</div>';
                        }
                        loadDetailsForMovie(movieId);
                    }
                } else {
                    document.getElementById('review-form-msg').innerText = 'Errore: ' + (result.error || 'Impossibile aggiungere la recensione');
                }
            })
            .catch(() => {
                document.getElementById('review-form-msg').innerText = 'Errore di rete';
            });
        }
    });

    // Funzione per caricare i dettagli (attori, crew, ecc.)
    function loadDetailsForMovie(movieId) {

        
       // ...existing code...
        const reviewsDiv = document.querySelector(`.rottentomatoes-list[data-movie-title]`);
        if (
            reviewsDiv &&
            reviewsDiv.children.length === 1 &&
            reviewsDiv.children[0].innerText === 'Caricamento recensioni...'
        ) {
            const movieTitle = reviewsDiv.getAttribute('data-movie-title');
            fetch(`/films/rottentomatoes/${encodeURIComponent(movieTitle)}`)
                .then(res => res.json())
                .then(data => {
                    reviewsDiv.innerHTML = '';

                    // Rimuovi eventuale link precedente
                    const prevLink = document.querySelector('.rottentomatoes-link');
                    if (prevLink) prevLink.remove();

                    // Se c'è almeno una recensione con link, mostra il link subito dopo il titolo
                    const firstWithLink = data.find(r => r.rotten_tomatoes_link && r.rotten_tomatoes_link.trim() !== "");
                    if (firstWithLink) {
                        const fullLink = 'https://rottentomatoes.com/' + firstWithLink.rotten_tomatoes_link.replace(/^\/+/, '');
                        const linkHtml = `
                            <div class="rottentomatoes-link mb-3">
                                <a href="${fullLink}" target="_blank" rel="noopener" class="btn btn-outline-success">
                                    Vai alla pagina Rotten Tomatoes
                                </a>
                            </div>
                        `;
                        // Inserisci subito dopo il titolo "Recensioni rottentomatoes"
                        const section = reviewsDiv.closest('section');
                        if (section) {
                            const h3 = section.querySelector('h3');
                            if (h3) {
                                h3.insertAdjacentHTML('afterend', linkHtml);
                            }
                        }
                    }

                    if (data.length === 0) {
                        reviewsDiv.innerHTML = '<div class="col-12">Nessuna recensione trovata.</div>';
                    } else {
                        renderReviewsWithPagination(reviewsDiv, data, 0, 9);
                    }
                        })
                        .catch(() => {
                            reviewsDiv.innerHTML = '<div class="col-12">Errore nel caricamento delle recensioni.</div>';
                        });
                    }



        // Countries
        const ulCountries = document.querySelector(`ul.countries-list[data-movie-id="${movieId}"]`);
        if (ulCountries && ulCountries.children.length === 1 && ulCountries.children[0].innerText === 'Caricamento...') {
            fetch(`/films/countries/${movieId}`)
                .then(res => res.json())
                .then(data => {
                    ulCountries.innerHTML = '';
                    if (data.length === 0) {
                        ulCountries.innerHTML = '<li>Nessun paese trovato.</li>';
                    } else {
                        data.forEach(country => {
                            ulCountries.innerHTML += `<li>${country.country}</li>`;
                        });
                    }
                })
                .catch(() => {
                    ulCountries.innerHTML = '<li>Errore nel caricamento dei countries.</li>';
                });
        }

        // Generi
        const ulGenres = document.querySelector(`ul.genres-list[data-movie-id="${movieId}"]`);
        if (ulGenres && ulGenres.children.length === 1 && ulGenres.children[0].innerText === 'Caricamento...') {
            fetch(`/films/genres/${movieId}`)
                .then(res => res.json())
                .then(data => {
                    ulGenres.innerHTML = '';
                    if (data.length === 0) {
                        ulGenres.innerHTML = '<li>Nessun genere trovato.</li>';
                    } else {
                        data.forEach(genre => {
                            ulGenres.innerHTML += `<li>${genre.genre}</li>`;
                        });
                    }
                })
                .catch(() => {
                    ulGenres.innerHTML = '<li>Errore nel caricamento dei generi.</li>';
                });
        }

        // Lingue
        const ulLanguages = document.querySelector(`ul.languages-list[data-movie-id="${movieId}"]`);
        if (ulLanguages && ulLanguages.children.length === 1 && ulLanguages.children[0].innerText === 'Caricamento...') {
            fetch(`/films/languages/${movieId}`)
                .then(res => res.json())
                .then(data => {
                    ulLanguages.innerHTML = '';
                    if (data.length === 0) {
                        ulLanguages.innerHTML = '<li>Nessuna lingua trovata.</li>';
                    } else {
                        data.forEach(language => {
                            ulLanguages.innerHTML += `<li>${language.language} <span class="text-muted">(${language.type})</span></li>`;
                        });
                    }
                })
                .catch(() => {
                    ulLanguages.innerHTML = '<li>Errore nel caricamento delle lingue.</li>';
                });
        }

        // Releases
        const ulReleases = document.querySelector(`ul.releases-list[data-movie-id="${movieId}"]`);
        if (ulReleases && ulReleases.children.length === 1 && ulReleases.children[0].innerText === 'Caricamento...') {
            fetch(`/films/releases/${movieId}`)
                .then(res => res.json())
                .then(data => {
                ulReleases.innerHTML = '';
                if (data.length === 0) {
                    ulReleases.innerHTML = '<li>Nessuna release trovata.</li>';
                } else {
                    // Trova la release più vecchia per ogni tipo
                    const oldestByType = {};
                    data.forEach(release => {
                        const type = release.type || 'Altro';
                        const date = new Date(release.date);
                        if (!oldestByType[type] || new Date(oldestByType[type].date) > date) {
                            oldestByType[type] = release;
                        }
                    });
                    // Mostra solo la più vecchia per ogni tipo
                    Object.values(oldestByType).forEach(release => {
                        ulReleases.innerHTML += `<li>
                            <strong>Tipo:</strong> ${release.type} |
                            <strong>Data:</strong> ${release.date} |
                            <strong>Rating:</strong> ${release.rating}
                        </li>`;
                    });
                }
            })
                .catch(() => {
                    ulReleases.innerHTML = '<li>Errore nel caricamento delle release.</li>';
                });
        }

        // Studios
        const ulStudios = document.querySelector(`ul.studios-list[data-movie-id="${movieId}"]`);
        if (ulStudios && ulStudios.children.length === 1 && ulStudios.children[0].innerText === 'Caricamento...') {
            fetch(`/films/studios/${movieId}`)
                .then(res => res.json())
                .then(data => {
                    ulStudios.innerHTML = '';
                    if (data.length === 0) {
                        ulStudios.innerHTML = '<li>Nessuno studio trovato.</li>';
                    } else {
                        data.forEach(studio => {
                            ulStudios.innerHTML += `<li>${studio.studio}</li>`;
                        });
                    }
                })
                .catch(() => {
                    ulStudios.innerHTML = '<li>Errore nel caricamento degli studios.</li>';
                });
        }

        // Themes
        const ulThemes = document.querySelector(`ul.themes-list[data-movie-id="${movieId}"]`);
        if (ulThemes && ulThemes.children.length === 1 && ulThemes.children[0].innerText === 'Caricamento...') {
            fetch(`/films/themes/${movieId}`)
                .then(res => res.json())
                .then(data => {
                    ulThemes.innerHTML = '';
                    if (data.length === 0) {
                        ulThemes.innerHTML = '<li>Nessun tema trovato.</li>';
                    } else {
                        data.forEach(theme => {
                            ulThemes.innerHTML += `<li>${theme.theme}</li>`;
                        });
                    }
                })
                .catch(() => {
                    ulThemes.innerHTML = '<li>Errore nel caricamento dei temi.</li>';
                });
        }
    }

    // Carica dettagli automaticamente nella pagina dettaglio
    if (document.body.classList.contains('film-details-page')) {
        const movieId = document.querySelector('[data-movie-id]')?.getAttribute('data-movie-id');
        if (movieId) loadDetailsForMovie(movieId);
    }

    // Gestione dettagli film nella lista (collapse)
    document.querySelectorAll('.btn[data-bs-toggle="collapse"]').forEach(function(btn) {
        btn.addEventListener('click', function(e) {
            const movieId = this.getAttribute('data-bs-target').replace('#details-', '');
            loadDetailsForMovie(movieId);
        });
    });

   


 
function renderReviewsWithPagination(reviewsDiv, data, currentPage = 0, pageSize = 9) {
    reviewsDiv.innerHTML = '';

    const totalPages = Math.ceil(data.length / pageSize);
    const start = currentPage * pageSize;
    const end = start + pageSize;
    const pageReviews = data.slice(start, end);

    // Griglia 3x3
    let gridHtml = '<div class="row">';
    pageReviews.forEach(review => {
        gridHtml += `
            <div class="col-12 col-md-4 mb-3">
                <div class="card h-100 position-relative">
                    ${review.top_critic ? `
                        <span class="position-absolute top-0 end-0 m-2" style="color: #d32f2f; font-weight: bold; font-size: 1.1em;">
                            <span style="vertical-align: middle;">Top critic</span>
                            <span style="color: #d32f2f; font-size: 1.3em; vertical-align: middle;">&#11088;</span>
                        </span>
                    ` : ''}
                    <div class="card-body">
                        <h5 class="card-title mb-2">${review.critic_name}</h5>
                        <h6 class="card-subtitle mb-2 text-muted">${review.publisher_name}</h6>
                        <p class="mb-1"><em>${review.review_type}</em> - <span>Score: ${review.review_score ?? 'N/A'}</span></p>
                        <small class="text-muted">${review.review_date ? new Date(review.review_date).toLocaleDateString() : ''}</small>
                        <p class="card-text mt-2">${review.review_content}</p>
                    </div>
                </div>
            </div>
        `;
    });
    gridHtml += '</div>';

   
    let arrowsHtml = `
        <div class="d-flex justify-content-between align-items-center mb-2">
            <button class="btn btn-outline-secondary btn-sm review-arrow" data-dir="prev" ${currentPage === 0 ? 'disabled' : ''}>
                &#8592;
            </button>
            <span>Pagina ${totalPages === 0 ? 0 : currentPage + 1} di ${totalPages}</span>
            <button class="btn btn-outline-secondary btn-sm review-arrow" data-dir="next" ${(currentPage === totalPages - 1 || totalPages === 0) ? 'disabled' : ''}>
                &#8594;
            </button>
        </div>
    `;

    reviewsDiv.innerHTML = arrowsHtml + gridHtml;

    // Eventi frecce
    reviewsDiv.querySelectorAll('.review-arrow').forEach(btn => {
        btn.onclick = function() {
            const dir = this.getAttribute('data-dir');
            let newPage = currentPage + (dir === 'next' ? 1 : -1);
            renderReviewsWithPagination(reviewsDiv, data, newPage, pageSize);
        };
    });
}


function renderGridWithPagination(container, data, currentPage = 0, pageSize = 9, type = "actor") {
        container.innerHTML = '';
        const totalPages = Math.ceil(data.length / pageSize);
        const start = currentPage * pageSize;
        const end = start + pageSize;
        const pageItems = data.slice(start, end);

        // Griglia 3x3
        let gridHtml = '<div class="row">';
        pageItems.forEach((item, idx) => {
            if (idx % 3 === 0 && idx !== 0) gridHtml += '</div><div class="row">';
            if (type === "actor") {
                gridHtml += `<div class="col-md-4 mb-2">
                    <div class="card p-2">
                        <strong>
                            <a href="/actors/by-name/${encodeURIComponent(item.name)}" class="actor-link text-decoration-none">
                                ${item.name}
                            </a>
                        </strong>
                        <div class="text-muted small">${item.role || item.character || ''}</div>
                    </div>
                </div>`;
            }  
            else if (type === "crew") {
                gridHtml += `<div class="col-md-4 mb-2">
                    <div class="card p-2">
                        <strong>
                            <a href="/crews/by-name/${encodeURIComponent(item.name)}" class="crew-link text-decoration-none">
                                ${item.name}
                            </a>
                        </strong>
                        <div class="text-muted small">${item.role || ''}</div>
                    </div>
                </div>`;
            } else {
                gridHtml += `<div class="col-md-4 mb-2">
                    <div class="card p-2">
                        <strong>${item.role || item.job || ''}</strong>
                        <div>${item.name || ''}</div>
                    </div>
                </div>`;
            }
        });
        gridHtml += '</div>';

        // ...resto invariato...
        let arrowsHtml = '';
        if (totalPages > 1) {
            arrowsHtml = `
                <div class="d-flex justify-content-between align-items-center mb-2">
                    <button class="btn btn-outline-secondary grid-arrow" data-dir="prev" ${currentPage === 0 ? 'disabled' : ''}>&lt;</button>
                    <span>Pagina ${currentPage + 1} di ${totalPages}</span>
                    <button class="btn btn-outline-secondary grid-arrow" data-dir="next" ${currentPage === totalPages - 1 ? 'disabled' : ''}>&gt;</button>
                </div>
            `;
        }

        container.innerHTML = arrowsHtml + gridHtml;

        // Eventi frecce
        container.querySelectorAll('.grid-arrow').forEach(btn => {
            btn.addEventListener('click', () => {
                const dir = btn.getAttribute('data-dir');
                const newPage = dir === 'prev' ? currentPage - 1 : currentPage + 1;
                renderGridWithPagination(container, data, newPage, pageSize, type);
            });
        });
    }


    // Caricamento attori e crew nella pagina dettagli
    function loadActorsAndCrews(movieId) {
        // Attori
        const actorsDiv = document.querySelector(`.actors-grid[data-movie-id="${movieId}"]`);
        if (actorsDiv) {
            fetch(`/films/actors/${movieId}`)
                .then(res => res.json())
                .then(data => {
                    if (data.length > 0) {
                        renderGridWithPagination(actorsDiv, data, 0, 9, "actor");
                    } else {
                        actorsDiv.innerHTML = '<div class="text-center">Nessun attore trovato.</div>';
                    }
                })
                .catch(() => {
                    actorsDiv.innerHTML = '<div class="text-center text-danger">Errore nel caricamento attori.</div>';
                });
        }
        // Crew
        const crewsDiv = document.querySelector(`.crews-grid[data-movie-id="${movieId}"]`);
        if (crewsDiv) {
            fetch(`/films/crews/${movieId}`)
                .then(res => res.json())
                .then(data => {
                    if (data.length > 0) {
                        renderGridWithPagination(crewsDiv, data, 0, 9, "crew");
                    } else {
                        crewsDiv.innerHTML = '<div class="text-center">Nessun membro crew trovato.</div>';
                    }
                })
                .catch(() => {
                    crewsDiv.innerHTML = '<div class="text-center text-danger">Errore nel caricamento crew.</div>';
                });
        }
    }

    // All'interno del DOMContentLoaded:
    if (document.body.classList.contains('film-details-page')) {
        const movieId = document.querySelector('[data-movie-id]')?.getAttribute('data-movie-id');
        if (movieId) {
            loadDetailsForMovie(movieId);
            loadActorsAndCrews(movieId);
        }
    }
});