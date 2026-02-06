/*
**********************  HEY BRO, THIS IS DIRTY CODE \{^_^}/ - GOOD LUCK !!! ****************************
*/

fetch("./header.html")
  .then(function (res) {
    return res.text();
  })
  .then(function (res) {
    document.getElementById("header").innerHTML = res;
    let headerRight = document.querySelector(".header-right");
    let lastname = localStorage.getItem("lastname");
    if(lastname != null) {
      headerRight.innerHTML = lastname;
    }
  });

fetch("./footer.html")
  .then(function (res) {
    return res.text();
  })
  .then(function (res) {
    document.getElementById("footer").innerHTML = res;
  });

const IMAGE_URL = "http://localhost:8026";
let data = document.querySelector(".box-search #form-group #name").value;
function search(pageNumber) {
  let btnSearch = document.querySelector("#search");
  btnSearch.addEventListener("click", function() {
    let movieRequest = {
      pageNumber: pageNumber,
      name: document.querySelector(".box-search #form-group #name").value,
      genre: document.querySelector(".box-search #form-group #genre").value,
      episode: document.querySelector(".box-search #form-group #episode").value
    }
    renderMovies(movieRequest);
  })
  let movieRequest = {
    pageNumber: pageNumber,
  }
  renderMovies(movieRequest);
}

//select genre
function getGenre(genres) {
  let selectGenre = document.querySelector(".box-search #form-group select");
  selectGenre.innerHTML = "";
  Object.entries(genres).forEach(function(item) {
    let option = document.createElement("option");
    option.value = item[0];
    option.text = item[1];
    selectGenre.appendChild(option);
  })
}
let responseJwt = localStorage.getItem("token");
//hiển thị danh sách movie
function renderMovies(movieRequest) {
  let api = "http://localhost:8026/api/admin/movies";
  let options = {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      Authorization: "Bearer " + responseJwt
    },
    body: JSON.stringify(movieRequest)
  };
  fetch(api, options)
    .then(function (movies) {
      return movies.json();
    })
    .then(function (movies) {
      let tbody = document.querySelector(".table-list #tbody");
      tbody.innerHTML = "";
      let i = 0;
      movies.movieResponses.forEach(function (item) {
        i++;
         let tr = document.createElement("tr");
         tr.innerHTML = `
               <td>${(movieRequest.pageNumber - 1)*4 + i}</td>
               <td>${item.name}</td>
               <td>${item.genre}</td>
               <td>${item.duration}</td>
               <td>${item.episodes}</td>
               <td><img src="${IMAGE_URL}/images/${item.imageUrl}"></td>
               <td><button class="btnUpdate" data-id="${item.id}">update</button>|<button class="btnDelete" data-id="${item.id}">delete</button></td>
            `;
         tbody.appendChild(tr);
      });
      getGenre(movies.genres);
      getPagination(movies.totalPage);
    });
    
}
let movieRequest = {
    pageNumber:1,
    name: null,
    genre: null,
    episode: null
}
renderMovies(movieRequest);

//xử lý phân trang
function getPagination(pageNumber) {
  let pagination = document.querySelector(".pagination");
  pagination.innerHTML = "";
  for(let i = 0; i < pageNumber; i++) {
    let a = document.createElement("a");
    a.href = "#";
    a.textContent = i + 1;
    a.dataset.page = i + 1;
    a.addEventListener("click", function() {
      search(a.dataset.page);
    })
    pagination.appendChild(a);
  }
}

//nút ADD
let btnADD = document.getElementById("btnAdd");
function toPageEditMovie() {
  let api = "http://localhost:8026/api/admin/form-edit";
  let options = {
    method: "GET",
    headers: {
      Authorization: "Bearer " + responseJwt
    }
  };
  btnADD.addEventListener("click", function (e) {
    fetch(api, options)
      .then(function (movie) {
        return movie.json();
      })
      .then(function (movie) {
        localStorage.setItem("movieResponse", JSON.stringify(movie)); //localStorage chỉ được lưu được chuỗi String nên phải parse sang JSON
        window.location.href = "edit.html";
      });
  });
}
toPageEditMovie();

//nút Update
function btnUpdateMovie(movieId) {
  let api = `http://localhost:8026/api/admin/movie-edit/${movieId}`;
  let options = {
    method: "GET",
    headers: {
      Authorization: "Bearer " + responseJwt
    }
  };
  fetch(api, options)
    .then(function (movie) {
      return movie.json();
    })
    .then(function (movie) {
      localStorage.removeItem("movieResponse");
      localStorage.setItem("movieResponse", JSON.stringify(movie));
      window.location.href = "edit.html";
    });
}
document.querySelector(".table-list").addEventListener("click", function (e) {
   if (e.target.classList.contains("btnUpdate")) {
      let movieId = e.target.dataset.id;
      btnUpdateMovie(movieId);
   }
});

//xử lý nút Delete
function initDialog() {
   document.querySelector(".table-list").addEventListener("click", function(e){
      if(e.target.classList.contains("btnDelete")) {        
         let dialog = document.querySelector("#confirm-box");
         dialog.showModal();
         buttonNo(dialog); 
         dialog.value = e.target.dataset.id;
         buttonYes(dialog.value);     
      }
   })
}
//hộp thoại check confirm
fetch("./confirm-delete.html")
   .then(function (res) {
      return res.text();
   })
   .then(function (res) {
      document.getElementById("dialog-box").innerHTML = res;
      initDialog();
   });

//xử lý button NO trong dialog confirm-delete movie
function buttonNo(dialog) {
   let btnNo = document.querySelector("#btnNO");
   btnNo.addEventListener("click", function() {
      dialog.close();
   })
}
//xử lý button YES trong dialog confirm-delete movie
function buttonYes(id) {
   let btnYes = document.querySelector("#btnYES");
   btnYes.addEventListener("click", function () {
      deleteMovie(id);
   })
}

function deleteMovie(id) {
   let api = `http://localhost:8026/api/admin/delete-movie/${id}`;
   let options = {
      method: "DELETE",
      headers: {
        Authorization: "Bearer " + responseJwt
      }
   }
   fetch(api, options)
       .then(function(res){
         return res.json();
       })
       .then(function(res){
         let dialog = document.querySelector("#confirm-box");
         dialog.close();
         alert(res.message);
         renderMovies();
       })
}

