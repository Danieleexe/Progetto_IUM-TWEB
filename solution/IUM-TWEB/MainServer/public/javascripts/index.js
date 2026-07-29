document.addEventListener('DOMContentLoaded', function () {
    const cards = document.querySelectorAll('.top-rated-card');
    const leftArrow = document.getElementById('leftArrow');
    const rightArrow = document.getElementById('rightArrow');
    const row = document.querySelector('#topRatedRow .row');
    let start = 0;
    const visible = 3;

    // Imposta la larghezza della row per abilitare lo scroll
    row.style.transition = 'transform 0.5s cubic-bezier(0.4,0,0.2,1)';
    row.style.willChange = 'transform';

   function updateCards() {
  
    // Mostra solo le card visibili, nascondi le altre
    cards.forEach((card, i) => {
        if (i >= start && i < start + visible) {
            card.classList.remove('d-none');
        } else {
            card.classList.add('d-none');
        }
    });

    // Disabilita le frecce ai limiti
    leftArrow.disabled = start === 0;
    rightArrow.disabled = start + visible >= cards.length;
}

    leftArrow.addEventListener('click', () => {
        if (start >= visible) {
            start -= visible;
        } else {
            start = 0;
        }
        updateCards();
    });

    rightArrow.addEventListener('click', () => {
        if (start + visible < cards.length) {
            start += visible;
            if (start + visible > cards.length) start = cards.length - visible;
        }
        updateCards();
    });

    // Al resize aggiorna la posizione per evitare glitch
    window.addEventListener('resize', updateCards);

    updateCards();
    
    // Gestione upcoming
    const upcomingCards = document.querySelectorAll('.upcoming-card');
    const leftArrowUpcoming = document.getElementById('leftArrowUpcoming');
    const rightArrowUpcoming = document.getElementById('rightArrowUpcoming');
    const upcomingRow = document.querySelector('#upcomingRow .row');
    let startUpcoming = 0;
    const visibleUpcoming = 3;

    if (upcomingRow) {
        upcomingRow.style.transition = 'transform 0.5s cubic-bezier(0.4,0,0.2,1)';
        upcomingRow.style.willChange = 'transform';
    }

    function updateUpcomingCards() {
        upcomingCards.forEach((card, i) => {
            if (i >= startUpcoming && i < startUpcoming + visibleUpcoming) {
                card.classList.remove('d-none');
            } else {
                card.classList.add('d-none');
            }
        });
        leftArrowUpcoming.disabled = startUpcoming === 0;
        rightArrowUpcoming.disabled = startUpcoming + visibleUpcoming >= upcomingCards.length;
    }

    if (leftArrowUpcoming && rightArrowUpcoming) {
        leftArrowUpcoming.addEventListener('click', () => {
            if (startUpcoming >= visibleUpcoming) {
                startUpcoming -= visibleUpcoming;
            } else {
                startUpcoming = 0;
            }
            updateUpcomingCards();
        });

        rightArrowUpcoming.addEventListener('click', () => {
            if (startUpcoming + visibleUpcoming < upcomingCards.length) {
                startUpcoming += visibleUpcoming;
                if (startUpcoming + visibleUpcoming > upcomingCards.length) startUpcoming = upcomingCards.length - visibleUpcoming;
            }
            updateUpcomingCards();
        });
    }

    updateUpcomingCards();

    // Gestione migliori film italiani
    const italianCards = document.querySelectorAll('.top-italian-card');
    const leftArrowItalian = document.getElementById('leftArrowItalian');
    const rightArrowItalian = document.getElementById('rightArrowItalian');
    const italianRow = document.querySelector('#topItalianRow .row');
    let startItalian = 0;
    const visibleItalian = 3;

    if (italianRow) {
        italianRow.style.transition = 'transform 0.5s cubic-bezier(0.4,0,0.2,1)';
        italianRow.style.willChange = 'transform';
    }

    function updateItalianCards() {
        italianCards.forEach((card, i) => {
            if (i >= startItalian && i < startItalian + visibleItalian) {
                card.classList.remove('d-none');
            } else {
                card.classList.add('d-none');
            }
        });
        leftArrowItalian.disabled = startItalian === 0;
        rightArrowItalian.disabled = startItalian + visibleItalian >= italianCards.length;
    }

    if (leftArrowItalian && rightArrowItalian) {
        leftArrowItalian.addEventListener('click', () => {
            if (startItalian >= visibleItalian) {
                startItalian -= visibleItalian;
            } else {
                startItalian = 0;
            }
            updateItalianCards();
        });

        rightArrowItalian.addEventListener('click', () => {
            if (startItalian + visibleItalian < italianCards.length) {
                startItalian += visibleItalian;
                if (startItalian + visibleItalian > italianCards.length) startItalian = italianCards.length - visibleItalian;
            }
            updateItalianCards();
        });
    }

    updateItalianCards();
    
});