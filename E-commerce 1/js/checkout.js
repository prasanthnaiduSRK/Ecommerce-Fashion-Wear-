const params = new URLSearchParams(window.location.search);
const productId = params.get("productId");

// FETCH PRODUCT
fetch(`http://localhost:9090/api/products/${productId}`)
  .then(res => res.json())
  .then(product => {
    document.getElementById("productSummary").innerHTML = `
      <h3>${product.productName}</h3>
      <p>₹${product.price}</p>
    `;
    window.selectedProduct = product;
  })
  .catch(err => console.error("Error:", err));

// PLACE ORDER
window.placeOrder = function () {

  let change = 1;

    fetch(`http://localhost:9090/api/orders/product/${productId}?change=${change}`, {
    method: "POST",
    headers: {
      "Authorization": "Bearer " + localStorage.getItem("token"),
      "Content-Type": "application/json"
    },
    body: JSON.stringify({})
  })
  .then(res => {
    if (!res.ok) throw new Error("Order failed: " + res.status);
    return res.text();
  })
  .then(() => {
    alert("Order placed successfully ✅");
    window.location.href = "index.html";
  })
  .catch(err => console.error(err));
};