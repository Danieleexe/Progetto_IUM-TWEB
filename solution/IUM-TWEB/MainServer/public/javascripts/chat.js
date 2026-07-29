
let name = null;
let roomNo = null;
let socket = io();
let availableRooms = [];
let isTopCritic = false; // Nuova variabile

function init() {
    document.getElementById('initial_form').style.display = 'block';
    document.getElementById('chat_interface').style.display = 'none';

    socket.on('joined', function (room, userObj) {
        // userObj ora è un oggetto: { name, isTopCritic }
        if (userObj.name === name) {
            hideLoginInterface(room, userObj);
        } else {
            writeOnHistory(renderUserBadge(userObj) + ' joined room ' + room);
        }
    });

    socket.on('chat', function (room, userObj, chatText) {
        let who = userObj.name;
        if (userObj.name === name) who = 'Me';
        writeOnHistory(renderUserBadge(userObj) + ': ' + chatText);
    });

    socket.on('rooms list', function(rooms) {
        availableRooms = rooms;
        renderRoomsList();
    });

    socket.emit('get rooms');
}

function renderUserBadge(userObj) {
    if (userObj.isTopCritic) {
        return `<span class="badge bg-danger me-1">Top Critic</span><b>${userObj.name}</b>`;
    }
    return `<b>${userObj.name}</b>`;
}

function renderRoomsList() {
    let ul = document.getElementById('rooms_ul');
    ul.innerHTML = '';
    availableRooms.forEach(room => {
        let li = document.createElement('li');
        li.className = 'list-group-item list-group-item-action';
        li.style.cursor = 'pointer';
        li.textContent = room;
        li.onclick = function() {
            let userName = prompt('Inserisci il tuo nome per entrare nella stanza ' + room + ':');
            let topCritic = confirm('Vuoi entrare come Top Critic?');
            if (userName) {
                document.getElementById('name').value = userName;
                document.getElementById('roomNo').value = room;
                document.getElementById('isTopCritic').checked = topCritic;
                connectToRoom();
            }
        };
        ul.appendChild(li);
    });
}

function generateRoom() {
    roomNo = 'R' + Math.round(Math.random() * 10000);
    document.getElementById('roomNo').value = roomNo;
}

function sendChatText() {
    let chatText = document.getElementById('chat_input').value;
    socket.emit('chat', roomNo, { name, isTopCritic }, chatText);
}

function connectToRoom() {
    roomNo = document.getElementById('roomNo').value;
    name = document.getElementById('name').value;
    isTopCritic = document.getElementById('isTopCritic').checked;
    if (!name) name = 'Unknown-' + Math.random();
    socket.emit('create or join', roomNo, { name, isTopCritic });
}

function writeOnHistory(text) {
    let history = document.getElementById('history');
    let paragraph = document.createElement('p');
    paragraph.innerHTML = text;
    history.appendChild(paragraph);
    document.getElementById('chat_input').value = '';
}

function hideLoginInterface(room, userObj) {
    document.getElementById('initial_form').style.display = 'none';
    document.getElementById('chat_interface').style.display = 'block';
    // Mostra badge sopra il nome
    let badgeHtml = userObj.isTopCritic
        ? `<span class="badge bg-danger mb-2">Top Critic</span><br>`
        : '';
    document.getElementById('who_you_are').innerHTML = badgeHtml + userObj.name;
    document.getElementById('in_room').innerHTML = ' ' + room;
}

window.addEventListener('DOMContentLoaded', () => {});
