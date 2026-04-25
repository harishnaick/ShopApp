import { useEffect, useState } from 'react';
import api from '../services/api';

export default function HomePage() {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [message, setMessage] = useState('');

  async function loadProducts() {
    setLoading(true);
    setMessage('');
    try {
      const res = await api.get('/products');
      setProducts(res.data || []);
    } catch (e) {
      setMessage('Failed to load products. Is backend running on http://localhost:8081 ?');
    } finally {
      setLoading(false);
    }
  }

  async function addToCart(productId) {
    setMessage('');
    try {
      await api.post('/cart/items', { productId, quantity: 1 });
      setMessage('Added to cart.');
    } catch (e) {
      setMessage('Add to cart failed. Please login first.');
    }
  }

  useEffect(() => {
    loadProducts();
  }, []);

  return (
    <div>
      <div className="pageHeader">
        <h2>Products</h2>
        <button className="btn" onClick={loadProducts} type="button">
          Refresh
        </button>
      </div>

      {message ? <div className="alert">{message}</div> : null}

      {loading ? (
        <div className="muted">Loading...</div>
      ) : products.length === 0 ? (
        <div className="muted">No products found.</div>
      ) : (
        <div className="grid">
          {products.map((p) => (
            <div className="card" key={p.id}>
              <div className="cardTitle">{p.name}</div>
              <div className="price">₹{p.price}</div>
              <div className="muted">{p.description}</div>
              <div className="cardActions">
                <button className="btn" onClick={() => addToCart(p.id)} type="button">
                  Add to Cart
                </button>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

