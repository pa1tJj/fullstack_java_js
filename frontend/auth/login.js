export class UserDataLogin {
  constructor(username, password) {
    this.username = username;
    this.password = password;
  }
}
export function dataLogin() {
  let username = document.querySelector(
    ".box-login .form-group #username",
  ).value;
  let password = document.querySelector(
    ".box-login .form-group #password",
  ).value;
  let data = new UserDataLogin(username, password);
  return data;
}
export function btnLog() {
  document.querySelector(".box-login .form-group .btnLogin")
    .addEventListener("click", function () {
      let api = "http://localhost:8026/api/web/login";
      let options = {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(dataLogin()),
      };
      fetch(api, options)
        .then(function (response) {
          return response.json();
        })
        .then(function (response) {
          console.log(response);
          localStorage.setItem("token", response.token);
          localStorage.setItem("lastname", response.lastname);
          const payload = JSON.parse(atob(response.token.split(".")[1]));
          console.log(payload)
          if (payload.role.includes("ROLE_ADMIN") || payload.role.includes("ROLE_STAFF") || payload.role.includes("ROLE_MANAGER")) {
            window.location.href = "../admin/page_manager.html";
          } else {
            window.location.href = "main.html";
          }
        })
        .catch(function (resError) {
          console.log(resError);
        });
    });
}
