alert("JavaScript Loaded");
fetch("http://localhost:8080/songs")
.then(response => response.json())
.then(data => {

    let songs = document.getElementById("songs");

    data.forEach(song => {

        songs.innerHTML += `
            <hr>

            <h3>${song.bname}</h3>

            <p><b>Artist:</b> ${song.aname}</p>

            <p><b>Genre:</b> ${song.genre}</p>

            <audio controls>
                <source src="http://localhost:8080/${song.audioPath}" type="audio/mpeg">
            </audio>

            <br><br>
        `;

    });

});