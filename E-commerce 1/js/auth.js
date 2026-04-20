function loginUser() {

  const email = document.getElementById("loginEmail").value;
  const password = document.getElementById("loginPassword").value;


  fetch("http://localhost:9090/api/login", 
    {
    method: "POST",
    headers: 
    {
      "Content-Type": "application/json",
      // "Authorization": "Bearer " + localStorage.getItem("token")
    },
    body: JSON.stringify({
      email: email,
      password: password
    })
  })
  .then(response => {
    if (!response.ok) {
      throw new Error("Invalid email or password");
    }
    return response.json();
  })
  .then(data => {

  console.log("Login success:", data);

  localStorage.setItem("token", data.token);
  localStorage.setItem("role", data.role);

  localStorage.setItem("isLoggedIn", "true");
  localStorage.setItem("userEmail", email);
  localStorage.setItem("userName", data.email);

  window.location.href = "index.html";
})


  .catch(error => {
    alert("Invalid email or password");
    console.error("Error:", error);
  });
}



function signupUser() 
{
  const name = document.getElementById("signupName").value;
  const email = document.getElementById("signupEmail").value;
  const password = document.getElementById("signupPassword").value;

  // ✅ Get selected role from radio button
  const role = document.querySelector('input[name="role"]:checked').value;

 // console.log(name, email, password, role);
 fetch("http://localhost:9090/api/signup", 
  {
  method: "POST",
  headers: {
    "Content-Type": "application/json",
  },
  body: JSON.stringify({
    name: name,
    email: email,
    password: password,
    role: role
  })
})
.then(response => {
  if (!response.ok) {
    return response.text().then(err => { 
      throw new Error(err);
    });
  }
  return response.json();
})
.then(data => {
  alert("Account Created Successfully");
  window.location.href = "login.html";
})
.catch(error => {
  alert(error.message);   // ✅ now error shows on website
});
}

function togglePanel() {
  const container = document.getElementById("authContainer");
  container.classList.toggle("active");
}

document.getElementById("loginForm").addEventListener("submit", function(e) {
    e.preventDefault();   // stop page reload
    loginUser();
});