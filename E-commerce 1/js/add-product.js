function addProduct() 
{

  const newProduct = 
  {
    productName: document.getElementById("pname").value,
    price: document.getElementById("pprice").value,
    category: document.getElementById("pcategory").value,
    description: document.getElementById("pdesc").value,
    image: document.getElementById("pimage").value
  };

  fetch("http://localhost:9090/api/products/add", 
    {
    method: "POST",
    headers: 
    {
        "Content-Type": "application/json",
        "Authorization": "Bearer " + localStorage.getItem("token")
    },
    //credentials: "include",
    body: JSON.stringify(newProduct)
})
.then(async (res) => {

    // 🔥 check if request failed (like 403 for USER role)
    if (!res.ok)
         {
        const text = await res.text(); // read response safely
        throw new Error("Request failed: " + res.status + " " + text);
    }

    // if success → parse JSON
    return res.json();
})
.then(() => {
    alert("Product Added!");
    window.location.href = "index.html";
})
.catch((err) => {
    console.error(err);
    alert("Error: You may not have permission or request failed.");
});
}