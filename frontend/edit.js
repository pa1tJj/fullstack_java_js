
  var user = JSON.parse(localStorage.getItem("user"));
  var fullname = document.querySelector("#fullname");
  var email = document.querySelector("#email");
  var image = document.querySelector("#image");
  if(user != null) {
    fullname.value = user.fullname;
    email.value = user.email;
    image.value = user.image;
  }
function getUpdateUser() {
  var api = `http://localhost:8026/api/users/edit`;
  var userDTO = {
    id: user ? user.id : null,
    fullname: fullname.value,
    email: email.value,
    image: image.value
  };
  if(user != null) {
    userDTO.id = user.id;
  }
    userDTO.fullname = fullname.value;
    userDTO.email = email.value;
    userDTO.image = image.value;
  var options = {
    method: "PATCH",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(userDTO),
  };
  fetch(api, options)
      .then(function (data) {
          return data.json();
      })
      .then(function(message) {
        alert(message.message);
        window.location.href = "page.html";
      })
}
var btnUpdate = document.querySelector(".btnEdit");
btnUpdate.onclick = getUpdateUser;
