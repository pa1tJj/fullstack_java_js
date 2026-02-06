import { MovieSearch } from "./movieSearch.js";

export function getSearchData() {
    let name = document.querySelector("#search-name");
    let gen = document.querySelector("#genres");
    let search = new MovieSearch(name.value, gen.value);
    return search;
}