import { getBtn } from "./test.js";
fetch("./test.html")
    .then(function(res){
        return res.text();
    })
    .then(function(res){
        document.querySelector("#t2").innerHTML = res;
        getBtn(function(id){
            get(id)
        });
    });

    function get(id) {
        document.querySelector("#res").innerHTML = id;
    }