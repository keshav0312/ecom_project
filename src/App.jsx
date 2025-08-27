import React, { useEffect, useState } from "react";
import 'bootstrap/dist/css/bootstrap.min.css';

function ProductList() {
  const [categories, setCategories] = useState([]);
  const [products, setProducts] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState("");
  const [sortOrder, setSortOrder] = useState("asc");
  const [searchTerm, setSearchTerm] = useState("");

  const defaultImage =
    "https://via.placeholder.com/300x200.png?text=No+Image"; // fallback image

  // Fetch categories
  useEffect(() => {
    fetch("http://localhost:8080/category")
      .then((res) => res.json())
      .then((data) => setCategories(data))
      .catch((err) => console.error("Error fetching categories:", err));
  }, []);

  // Fetch products (by category or all)
  useEffect(() => {
    let url = "http://localhost:8080/products";
    if (selectedCategory) {
      url = `http://localhost:8080/product/${selectedCategory}`;
    }

    fetch(url)
      .then((res) => res.json())
      .then((data) => setProducts(data))
      .catch((err) => console.error("Error fetching products:", err));
  }, [selectedCategory]);

  // Sorting
  const sortProducts = (productsList) => {
    return [...productsList].sort((a, b) =>
      sortOrder === "asc" ? a.price - b.price : b.price - a.price
    );
  };

  // Apply filters: search + sort
  const getFilteredProducts = () => {
    let filtered = products;

    if (searchTerm.trim() !== "") {
      filtered = filtered.filter((p) =>
        p.name.toLowerCase().includes(searchTerm.toLowerCase())
      );
    }

    return sortProducts(filtered);
  };

  return (
    <div className="container mt-4">
      <h2 className="text-center mb-4">Our Products</h2>

      {/* Filters */}
      <div className="row mb-3">
        <div className="col-md-3">
          <select
            className="form-select"
            value={selectedCategory}
            onChange={(e) => setSelectedCategory(e.target.value)}
          >
            <option value="">All Categories</option>
            {categories.map((cat) => (
              <option key={cat.id} value={cat.id}>
                {cat.name}
              </option>
            ))}
          </select>
        </div>

        <div className="col-md-3">
          <select
            className="form-select"
            value={sortOrder}
            onChange={(e) => setSortOrder(e.target.value)}
          >
            <option value="asc">Price: Low → High</option>
            <option value="desc">Price: High → Low</option>
          </select>
        </div>

        <div className="col-md-6">
          <input
            type="text"
            className="form-control"
            placeholder="Search by product name..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
      </div>

      {/* Products */}
      <div className="row">
        {getFilteredProducts().length > 0 ? (
          getFilteredProducts().map((product) => (
            <div className="col-md-4 mb-4" key={product.id}>
              <div className="card shadow-sm h-100">
                <img
                  src={product.image_url ? product.image_url : defaultImage}
                  className="card-img-top"
                  alt={product.name}
                  style={{ height: "200px", objectFit: "cover" }}
                  onError={(e) => (e.target.src = defaultImage)} // fallback if image fails
                />
                <div className="card-body">
                  <h5 className="card-title">{product.name}</h5>
                  <p className="card-text text-muted">{product.description}</p>
                  <h6 className="text-success">₹ {product.price}</h6>
                </div>
              </div>
            </div>
          ))
        ) : (
          <p className="text-center">No products found.</p>
        )}
      </div>
    </div>
  );
}

export default ProductList;
