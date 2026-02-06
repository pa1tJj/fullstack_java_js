import { btnLog } from "../../auth/login.js";
import { getSearchData } from "./header.js";
import { MovieRequest } from "./movieRequest.js";

export function getHeader(onSearch, onHome) {
    fetch("./header.html")
        .then(function(res){
            return res.text();
        })
        .then(function(res){
            document.querySelector(".header").innerHTML = res;
            document.querySelector("#btnSearch").addEventListener("click", function(e) {
                let dataSearch = getSearchData();
                let movieRequest = new MovieRequest(dataSearch.name, dataSearch.genre, 1, 4);
                onSearch(movieRequest);
            });
            document.querySelector(".title #btnPage").addEventListener("click", function() {
                localStorage.removeItem("dataSearchSave");
                onHome(new MovieRequest(null, null, 1, 4))
            })
            document.querySelector("#login").addEventListener("click", function(e) {
                e.preventDefault();
                fetch("../auth/login.html")
                    .then(function(formLogin){
                        return formLogin.text();
                    })
                    .then(function(formLogin) {
                        document.querySelector(".body #content").innerHTML = formLogin;
                        document.querySelector(".pagination").innerHTML = "";
                    })
                    .then(function() {
                        btnLog();
                    })
            })
        })
        .then(function() {               
            let lastname = localStorage.getItem("lastname");
            let boxRight = document.querySelector(".name-tag");
            let login = document.querySelector("#login");
            let logout = document.querySelector("#signup")
            if(lastname != null) {
                login.innerHTML = "";
                logout.innerHTML = "";
                let select = document.createElement("select");
                select.className = "logout";
                let optionUser = document.createElement("option");
                optionUser.value = "lastname";
                optionUser.text = lastname;
                select.appendChild(optionUser);
                let optionLogout = document.createElement("option");
                optionLogout.text = "Logout";
                select.appendChild(optionLogout);
                boxRight.appendChild(select)
           } 
        }) 
        .then(function() {
            let token = localStorage.getItem("token");
            if(token != null) {
                document.querySelector(".logout").addEventListener("change", function() {
                let api = "http://localhost:8026/api/web/logout";
                let options = {
                    method: "GET",
                    headers: {
                        Authorization: "Bearer " + token
                    }
                }
                fetch(api, options) 
                    .then(function(res) {
                        localStorage.removeItem("token");
                        localStorage.removeItem("lastname");
                        return res.text();
                    })
                    .then(function(res){
                        window.location.href = "main.html";
                    })
                }) 
            }            
        });
}
export function getFooter() {
    fetch("./footer.html")
        .then(function(res){
            return res.text();
        })
        .then(function (res) {
            document.querySelector(".footer").innerHTML = res;
        });  
}


