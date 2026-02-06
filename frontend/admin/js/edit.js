// import { Movie } from "./movie.js";
const IMAGE_URL = "http://localhost:8026";
let btnEdit = document.querySelector("#btnEditMovie");
let movieResponse = JSON.parse(localStorage.getItem("movieResponse"));
function getOptionForGenre() {
    let select = document.querySelector("#genre");
    select.innerHTML = "";
    Object.entries(movieResponse.genres).forEach(function (data) {
        let option = document.createElement("option");
        option.value = data[0];
        option.text = data[1];
        if(movieResponse.genre === data[0]) {
            option.selected = true;
        }
        select.appendChild(option);
    })
}

function getData() {
    getOptionForGenre();
    let movieDTO = {
        name: document.querySelector("#name"),
        genre: document.querySelector("#genre"),
        duration: document.querySelector("#duration"),
        episodes: document.querySelector("#episodes"),
        image: document.querySelector("img")
    }
    movieDTO.name.value = movieResponse.name;
    movieDTO.duration.value = movieResponse.duration;
    movieDTO.episodes.value = movieResponse.episodes;
    movieDTO.image.src = IMAGE_URL + "/images/" + movieResponse.imageUrl; 
}
getData();
function addOrUpdateMovie() {
    let movieDTO = {
        id: movieResponse ? movieResponse.id : null,
        name: document.querySelector("#name").value,
        genre: document.querySelector("#genre").value,
        duration: document.querySelector("#duration").value,
        episodes: document.querySelector("#episodes").value,
        image: document.querySelector("#image")
    }
    const formData = new FormData();
    formData.append("image", movieDTO.image.files[0]);
    formData.append("movie", new Blob(
        [JSON.stringify(movieDTO)], 
        { type: "application/json" })
    );
    let api = "http://localhost:8026/api/admin/movie-edit";
    let options = {
        method: "POST", 
        body: formData
    }
    fetch(api, options)
        .then(function(movieRequest) {
            return movieRequest.json();
        })
        .then(function(message) {
            alert(message.message);
        })
}
btnEdit.addEventListener("click", function(e) {
    addOrUpdateMovie();
})
//xử lý sự kiện hiển thị ảnh khi chọn ảnh và hiện thị sau khi blor
document.querySelector("#image").addEventListener("change", function (param) {
    let picture = document.querySelector("img");
    picture.src = URL.createObjectURL(this.files[0]);
})


