/* ===== GET PRODUCT ID ===== */
const params = new URLSearchParams(window.location.search);
const productId = params.get("id");

const container = document.getElementById("productDetails");

/* ===== FETCH ===== */
fetch("http://localhost:9090/api/products")
  .then(res => res.json())
  .then(data => {

    const product = data.find(p => p.id == productId);
    if (!product) return;

    container.innerHTML = `
      
      <img src="http://localhost:9090/${product.imageurl}">

      <div class="product-info">
        <h2>${product.productName}</h2>

        <p class="product-price">₹${product.price}</p>

        <p class="product-stock">Available Stock : ${product.stock}</p>
        <p>${product.description || "No description available"}</p>

        <p><b>Category:</b> ${product.category}</p>
        <p><b>Seller:</b> ${product.seller}</p>

        <div class="product-actions">
          <button onclick="buyNow('${product.id}')">Buy Now</button>
          <button onclick="addToCart('${product.id}')">Add to Cart</button>
        </div>
      </div>
    `;
  });


/* ===== BUY NOW ===== */
function buyNow(id) 
{
  if (localStorage.getItem("isLoggedIn") !== "true") {
    alert("Please login to continue");
    return;
  }

  window.location.href = "checkout.html?productId=" + id;
}


/* ===== GET PRODUCT ID ===== */


/* ===== FETCH ===== */
fetch("http://localhost:9090/api/products")
  .then(res => res.json())
  .then(data => {

    const product = data.find(p => p.id == productId);
    if (!product) return;

    container.innerHTML = `
      <img src="http://localhost:9090/${product.imageurl}">

      <div class="product-info">
        <h2>${product.productName}</h2>

        <p class="product-price">₹${product.price}</p>

        <p class="product-stock">Available Stock : ${product.stock}</p>
        <p>${product.description || "No description available"}</p>

        <p><b>Category:</b> ${product.category}</p>
        <p><b>Seller:</b> ${product.seller}</p>

        <div class="product-actions">
          <button onclick="buyNow('${product.id}')">Buy Now</button>
          <button onclick="addToCart('${product.id}')">Add to Cart</button>
        </div>
      </div>
    `;

    // ✅ SHOW RELATED PRODUCTS
    showRelatedProducts(data, product);
  })
  .catch(err => console.error(err));


/* ===== BUY NOW ===== */
function buyNow(id) 
{
  if (localStorage.getItem("isLoggedIn") !== "true") {
    window.location.href = "signup.html";
    return;
  }

  window.location.href = "checkout.html?productId=" + id;
}


/* ===== OPEN PRODUCT ===== */
function openProduct(id) 
{
  window.location.href = `product.html?id=${id}`;
}


/* ===== RELATED PRODUCTS ===== */
function showRelatedProducts(allProducts, currentProduct) {

  const relatedContainer = document.getElementById("relatedProducts");
  if (!relatedContainer) return;

  const related = allProducts.filter(p =>
    p.category === currentProduct.category && p.id != currentProduct.id
  );

  const limited = related.slice(0, 4);

  // ✅ GRID WRAP (IMPORTANT)
  let html = `
    <h3 style="text-align:center;color:white;margin-bottom:15px;">
      You may also like
    </h3>

    <div class="related-grid">
  `;

  limited.forEach(p => {
    html += `
      <div class="related-card" onclick="openProduct('${p.id}')">

        <img src="http://localhost:9090/${p.imageurl}">

        <h4>${p.productName}</h4>
        <p class="related-price">₹${p.price}</p>

        <div class="related-btns">
          <button onclick="event.stopPropagation(); buyNow('${p.id}')">
            Buy
          </button>

          <button onclick="event.stopPropagation(); addToCart('${p.id}')">
            Cart
          </button>
        </div>

      </div>
    `;
  });

  html += `</div>`;

  relatedContainer.innerHTML = html;
}