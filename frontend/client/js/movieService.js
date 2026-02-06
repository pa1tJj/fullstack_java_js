const IMAGE_URL = "http://localhost:8026";
export function getMovieList(movieList = []) {
    let content = document.querySelector("#content");
    content.innerHTML = "";
    movieList.forEach(function(movie){
        let div = document.createElement("div");
        div.innerHTML = "";
        div.className = "movie-card";
        div.innerHTML = `
            <button data-id="${movie.id}" class="btnMovieDetail">
                <img src="${IMAGE_URL}/images/${movie.imageUrl}">
                <h3>${movie.name}</h3>
                <p>⏱ Thời lượng: ${movie.duration} phút</p>
                <p>🎬 Thể loại: ${movie.genre}</p>
                <p>📺 Số Tập: ${movie.episodes}</p>
            </button>
        `
        content.appendChild(div);
    })
}

//lấy danh sách các genre
export function getGenres(genres) {
    let genre = document.querySelector("#genres");
    genre.innerHTML = "";
    let defaultOption = document.createElement("option");
    defaultOption.value = "";
    defaultOption.text = "--Thể loại--";
    defaultOption.selected = true;
    defaultOption.disabled = true;
    genre.appendChild(defaultOption);
    Object.entries(genres).forEach(function(item) {
        let option = document.createElement("option");
        option.value = item[0];
        option.text = item[1];
        genre.appendChild(option);
    })
}

export function getBtnMovieDetail(callBackId) {
    document.querySelector("#content").addEventListener("click", function(e) {
        let btn = e.target.closest(".btnMovieDetail");
        if(btn) {
            callBackId(btn.dataset.id);
        }
    })
}

export function getMovieDetail(movie) {
    let body = document.querySelector(".body #content");
    let div = document.createElement("div");
    div.className = "detail";
    div.innerHTML = `
        <div id="left">
            <img src="${IMAGE_URL}/images/${movie.imageUrl}">
        </div>
        <div id="right">
            <h1>${movie.name}</h1>
            <p>Thể loại: ${movie.genre}</p>
            <p>Số tập: ${movie.episodes}</p>
            <p>Thời lượng: ${movie.duration} phút</p>
            </div>
        `     
    body.replaceChildren(div);
    document.querySelector(".pagination").innerHTML = "";
}