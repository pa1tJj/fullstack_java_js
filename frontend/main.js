//khu vực xử lý lấy dữ liệu dưới server render ra giao diện

function renderUsers() {
  var api = "http://localhost:8026/api/users";
  var options = {
    method: "GET",
    headers: {
      "Content-Type": "application/json",
    }
  };
  var users = [];
  fetch(api, options)
    .then(function (data) {
      return data.json();
    })
    .then(function (data) {
      users = data;
      var tbody = document.querySelector('#table-user');
      tbody.innerHTML = "";
      users.forEach(function(user) {
        var tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${user.id}</td>
            <td>${user.fullname}</td>
            <td>${user.email}</td>
            <td>${user.image}</td>
            <td><button class="btnEdit" data-id="${user.id}">edit</button>|<button class="btnDelete" data-id="${user.id}">delete</button></td>
          `
        tbody.appendChild(tr);
      })
    });
  }
  renderUsers();


//khu vực xử lý xóa data
var btnDeleteClick = document.querySelector('#table-user').addEventListener("click", function(e) {
    if (e.target.classList.contains("btnDelete")) {
        var userId = e.target.dataset.id;
        deleteUser(userId);
    }
});
function deleteUser(userId) { 
  var api = `http://localhost:8026/api/users/${userId}`;
  var options = {
    method: "DELETE",
  }
  fetch(api, options)
      .then(function (response) {
        return response.json();
      }) 
      .then(function(data) {
        alert(data.message);
        renderUsers();
      })
}

//khu vực xử lý edit data
var editUrl = "edit.html";
var btnEdit = document.querySelector('#table-user').addEventListener("click", function(e) {
    if (e.target.classList.contains("btnEdit")) {
        var userId = e.target.dataset.id;
        getUserForUpdate(userId);
    }
}); 
function getUserForUpdate(id) {
  var api = `http://localhost:8026/api/users/${id}`;
  var options = {
    method: 'POST',
  }
  fetch(api, options)
      .then(function(user) {
        return user.json();
      })
      .then(function(user) {
        localStorage.setItem("user", JSON.stringify(user));
        window.location.href = editUrl;
      })
}

function getAdd() {
  document.querySelector('#btnAdd').addEventListener("click", function(e){
    localStorage.clear();
      window.location.href = "edit.html";
  })
}
getAdd();



