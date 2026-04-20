// ===== PRODUCTS =====

let products = [];
document.addEventListener("DOMContentLoaded", () => {  
  console.log("Current Role:", localStorage.getItem("role"));  
});

fetch("http://localhost:9090/api/products")
  .then(res => res.json())
  .then(data => {
    products = data.map(p => ({
      id: p.id,
      name: p.productName,
      price: p.price,
      category: p.category,
      seller: p.seller,
      description: p.description,
      stock : p.stock,
      image: `http://localhost:9090/${p.imageurl}`
    }));

    renderProducts(products);
  })
  .catch(err => console.error("API error:", err));


// ===== CART =====
let cart = [];

function loadCart() {
  fetch("http://localhost:9090/api/cart/add")
    .then(res => res.json())
    .then(data => {
      cart = data;
      renderCart();
    })
    .catch(err => console.error("Cart load error:", err));
}

loadCart();


const productContainer = document.getElementById("productContainer");
const cartContainer = document.getElementById("cartContainer");
const totalPriceEl = document.getElementById("totalPrice");


// ===== LOGIN STATUS =====
function isLoggedIn() 
{
  return localStorage.getItem("isLoggedIn") === "true";
}


// ===== RENDER PRODUCTS =====
function renderProducts(list) 
{
  if (!productContainer) return;

  productContainer.innerHTML = "";

  list.forEach(p => {

    const shortDesc =
      p.description && p.description.length > 90
        ? p.description.slice(0, 90) + "..."
        : p.description || "No description available";

    // 🔥 ROLE CHECK
    const admin = isAdmin();

    productContainer.innerHTML += `
      <div class="product-card" onclick="openProduct('${p.id}')">

        <img src="${p.image}" class="product-img" alt="${p.name}">

        ${!admin ? `
        <button class="btn-buy-now"
          onclick="event.stopPropagation(); buyNow('${p.id}')">
          Buy Now
        </button>` : ""}

        <h3 class="product-name">${p.name}</h3>
        <p class="product-category">${p.category}</p>
        <p class="product-seller">by ${p.seller}</p>
        <p class="product-desc">${shortDesc}</p>
        <p class="product-price">₹${p.price}</p>

        <div class="btn-group">

          ${admin ? `
            <div class="stock-box">
<button onclick="event.stopPropagation(); updateStock(${p.id}, -1)">-</button>
              <span id="stock-${p.id}">${p.stock ?? 0}</span>
              <button onclick="event.stopPropagation(); updateStock(${p.id}, 1)">-</button>

</div>

            <button class="btn-delete"
              onclick="event.stopPropagation(); deleteProduct('${p.id}')">
              Delete
            </button>
          ` : `
            <button class="btn-buy"
              onclick="event.stopPropagation(); addToCart(${p.id})">
              Buy
            </button>

            <button class="btn-wishlist"
              onclick="event.stopPropagation(); addToWishlist('${p.id}')">
              ♡ Wishlist
            </button>
          `}

        </div>

      </div>
    `;
  });
}

//ADD To CART
function addToCart(id) {

    const product = products.find(p => p.id == id);
    if (!product) return;

    const token = localStorage.getItem("token");

    //if (!token) {
       // alert("Login first");
        //return;
  //  }

    if (!token) {
    window.location.href = "signup.html";
    return;
}

    fetch(`http://localhost:9090/api/cart/add?productId=${product.id}`, {
        method: "POST",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(res => {
        console.log("STATUS:", res.status);
        if (!res.ok) throw new Error("Request failed: " + res.status);
        return res.text();
    })
    .then(() => alert("Added to cart"))
    .catch(err => console.error(err));
}


// ===== LOAD CART =====
function loadCart() 
{

    let container = document.getElementById("cart-container");

    // 🔥 IMPORTANT FIX
    if (!container) 
      {
        console.log("Not cart page, skipping...");
        return;
    }

  }

    const email = localStorage.getItem("userEmail");
const token = localStorage.getItem("token");

fetch(`http://localhost:9090/api/cart/load?email=${email}`, {
    method: "GET",
    headers: {
        "Authorization": "Bearer " + token
    }
})
.then(res => {
    if (!res.ok) throw new Error("HTTP " + res.status);
    return res.json();
})
.then(data => {

    console.log("Cart data:", data);

    let container = document.getElementById("cart-container");
    if (!container) return;

    container.innerHTML = "";

    let total = 0;

    data.forEach(item => {

    let product = item.product || {};

    let img = product.imageurl
        ? "http://localhost:9090/" + product.imageurl
        : "http://localhost:9090/images/default.jpg";

    let price = product.price ?? 0;
    let qty = item.quantity ?? 1;

    total += price * qty;

    container.innerHTML += `
        <div class="cart-item">
            <img src="${img}">

            <div class="cart-details">
                <h3>${product.productName}</h3>
                <p>₹${price}</p>

                <div class="qty-box">
                    <button onclick="updateQty(${item.id}, -1)">-</button>
                    <span>${qty}</span>
                    <button onclick="updateQty(${item.id}, 1)">+</button>
                </div>
            </div>

            <button class="remove-btn" onclick="removeFromCart(${item.id})">
                Remove
            </button>
        </div>
    `;
});

    document.getElementById("cart-summary").innerHTML =
        `<h2>Total: ₹${total}</h2>`;
})
.catch(err => console.error(err));


// ===== REMOVE FROM CART =====
function removeFromCart(id) 
{

    fetch(`http://localhost:9090/api/cart/remove/${id}`, {
        method: "DELETE"
    })
    .then(res => res.json())
    .then(data => {
        loadCart(); // refresh UI
    })
    .catch(err => console.error("Remove cart error:", err));
}



function updateQty(id, change) {

    fetch(`http://localhost:9090/api/cart/update/${id}?change=${change}`, {
    method: "PUT"
})
.then(res => {
    if (res.status === 204) return null;
    return res.json();
})
.then(() => {
    loadCart();   // ✅ ALWAYS refresh
})
.catch(err => console.error("Qty update error:", err));
}

//stock update 
function updateStock(productId, change) {

    const token = localStorage.getItem("token");

    const stockEl = document.getElementById(`stock-${productId}`);
    let currentStock = parseInt(stockEl.innerText);

    let newStock = currentStock + change;

    if (newStock < 0) return;

    // 🔥 instant UI update
    stockEl.innerText = newStock;

    fetch(`http://localhost:9090/api/products/update/${productId}?change=${change}`, 
      {
        method: "PUT",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(res => {
        if (!res.ok) throw new Error("Stock update failed");
    })
    .catch(err => {
        console.error(err);
        alert("Error updating stock");

        // rollback UI if failed
       // stockEl.innerText = currentStock;
    });
}


function deleteProduct(id) 
{

    if (!confirm("Are you sure to delete this product?")) return;

    fetch(`http://localhost:9090/api/products/delete/${id}`, 
      {
        method: "DELETE",
        headers: 
        {
            "Authorization": "Bearer " + localStorage.getItem("token")
        }
    })
    .then(res => {
        if (!res.ok) {
            throw new Error("Delete failed");
        }
        return res.text(); // or json if backend returns json
    })
    .then(() => {
        alert("Product deleted successfully");
        
        // 🔥 refresh products
        products = products.filter(p => p.id != id);
        renderProducts(products);
    })
    .catch(err => {
        console.error(err);
        alert("Error deleting product");
    });
}

// ===== AUTO LOAD =====
window.onload = function ()
{
    loadCart();
};




// ===== FILTER =====
function filterCategory(cat) {
  if (cat === "All") {
    renderProducts(products);
  } else {
    const filtered = products.filter(p => p.category === cat);
    renderProducts(filtered);
  }
}


// ===== SEARCH =====
const searchInput = document.getElementById("searchInput");

if (searchInput)
   {

  searchInput.addEventListener("keyup", () => {
    const text = searchInput.value.toLowerCase();
    const filtered = products.filter(p =>
      p.name.toLowerCase().includes(text)
    );

    renderProducts(filtered);

  });

}


// ===== WISHLIST =====
function addToWishlist(id) {

  if (!isLoggedIn()) 
  {
    alert("Please login to continue");
    return;
  }

  alert("Added to wishlist!");

}


// ===== OPEN PRODUCT =====
function openProduct(id) 
{
  window.location.href = `product.html?id=${id}`;
}


// =====================================================
// ACCOUNT MENU SYSTEM
// =====================================================

function isAdmin()
 {
    const role = localStorage.getItem("role");
    return role && role.toUpperCase().includes("ADMIN");
}

document.addEventListener("DOMContentLoaded", function () {

  const signupBtn = document.getElementById("signupBtn");
  const accountMenu = document.getElementById("accountMenu");
  const logoutBtn = document.getElementById("logoutBtn");
  const dropdown = document.getElementById("dropdownMenu");
  const addProductBtn = document.getElementById("addProductBtn"); // 🔥 ADD THIS
  const name = localStorage.getItem("userName");
  const welcomeEl = document.getElementById("welcomeMessage");
  

  if(name && welcomeEl) {
      welcomeEl.innerHTML =
          "Hi " + name + " 👋 <br> \"Welcome back! Let's order what makes you comfortable.\"";
  }

  // 🔥 LOGIN CHECK
  if(localStorage.getItem("isLoggedIn") === "true") {

      if(signupBtn) signupBtn.style.display="none";
      if(accountMenu) accountMenu.style.display="block";

      // 🔥 ROLE CHECK
      if(addProductBtn) {
          if (isAdmin()) {
              addProductBtn.style.display = "inline-block";  // 👑 ADMIN
          } else {
              addProductBtn.style.display = "none";          // 👤 USER
          }
      }

  } else {
      // ❌ NOT LOGGED IN
      if(addProductBtn) addProductBtn.style.display="none";
  }

  // DROPDOWN
  if(accountMenu && dropdown){
    accountMenu.addEventListener("mouseenter", ()=> dropdown.style.display="block");
    accountMenu.addEventListener("mouseleave", ()=> dropdown.style.display="none");
  }

  // LOGOUT
  if(logoutBtn){
    logoutBtn.addEventListener("click", function(){

      localStorage.clear();

      window.location.href = "login.html";
    });
  }

});
  


const uploadBox = document.getElementById("uploadBox");
const fileInput = document.getElementById("fileInput");
const previewImg = document.getElementById("previewImg");
const form = document.getElementById("productForm");
const popup = document.getElementById("successPopup");

/* CLICK TO UPLOAD */
uploadBox.addEventListener("click", () => fileInput.click());

/* IMAGE PREVIEW */
fileInput.addEventListener("change", () => {
  const file = fileInput.files[0];
  if (file) {
    previewImg.src = URL.createObjectURL(file);
    previewImg.style.display = "block";
  }
});

/* DRAG & DROP */
uploadBox.addEventListener("dragover", (e) => {
  e.preventDefault();
  uploadBox.style.borderColor = "#FFD700";
});

uploadBox.addEventListener("dragleave", () => {
  uploadBox.style.borderColor = "rgba(255,255,255,0.2)";
});

uploadBox.addEventListener("drop", (e) => {
  e.preventDefault();
  const file = e.dataTransfer.files[0];

  if (file) {
    fileInput.files = e.dataTransfer.files;
    previewImg.src = URL.createObjectURL(file);
    previewImg.style.display = "block";
  }
});

/* SUCCESS POPUP */
form.addEventListener("submit", (e) => {
  e.preventDefault();

  popup.classList.add("show");

  setTimeout(() => {
    popup.classList.remove("show");
  }, 2500);

  form.reset();
  previewImg.style.display = "none";
});

function handleBuy(id) {
    const token = localStorage.getItem("token");

    if (!token) {
        window.location.href = "signup.html";
        return;
    }

    addToCart(id);
}

