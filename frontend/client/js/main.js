import  {Movie}  from "./movie.js";
import {getBtnMovieDetail, getGenres, getMovieDetail, getMovieList} from "./movieService.js";
import { getFooter, getHeader} from "./assembly.js";
import { MovieRequest } from "./movieRequest.js";
function setRequest(req) {
    localStorage.setItem("dataSearchSave", JSON.stringify(req));
    renderMovies(req);
}
getHeader(setRequest, renderMovies);
getFooter();

function renderMovies(movieRequest) {
    let movieList = [];
    let api = "http://localhost:8026/api/web/movies";
    let options = {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(movieRequest)
    };
    fetch(api, options)
        .then(function(movies){
            return movies.json();
        })
        .then(function(movies){
            movies.movieResponses.forEach(function(item){
                movieList.push(new Movie(item.id, item.name, item.duration, item.genre, item.episodes, item.imageUrl));
            })
            getMovieList(movieList);
            getGenres(movies.genres);
            getPaging(movies);
            getBtnMovieDetail(function(id){
                movieDetail(id);
            });       
        })
}
renderMovies(getDataSearchRequest());

function getPaging(request) {
    let pagination = document.querySelector(".pagination");
    pagination.innerHTML = "";
    for(let i = 0; i < request.totalPage; i++) {
        let a = document.createElement("a");
        a.href = "#";
        a.textContent = i + 1;
        a.dataset.page = i + 1;
        a.addEventListener("click", function() {
            let dataSearch = JSON.parse(localStorage.getItem("dataSearchSave"));
            if(dataSearch == null) {
                renderMovies(new MovieRequest(request.name, request.genre, a.dataset.page, 4));
            } else if(dataSearch.name != null || dataSearch.genre != null ) {
                renderMovies(new MovieRequest(dataSearch.name, dataSearch.genre, a.dataset.page, 4));
            }
        })
        pagination.appendChild(a);
    }
}

function getDataSearchRequest() {
    let request = new MovieRequest(null, null, 1, 4);
    return request;
}

function movieDetail(movieId) {
    let api = `http://localhost:8026/api/web/movie-detail?movieId=${movieId}`;
    let options = {
        method: "GET"
    };
    fetch(api, options)
        .then(function(movie){
            return movie.json();
        })
        .then(function(movie) {
            getMovieDetail(movie);
        })
}
