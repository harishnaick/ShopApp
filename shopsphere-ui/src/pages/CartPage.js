import { useEffect, useState } from 'react';
import api from '../services/api';

export default function CartPage() {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [message, setMessage] = useState('');

  async function loadCart() {
    setLoading(true);
    setMessage('');
    try {
      const res = await api.get('/cart');
      setItems(res.data || []);
    } catch (e) {
      setMessage('Failed to load cart. Please login first.');
      setItems([]);
    } finally {
      setLoading(false);
    }
  }

  async function removeItem(productId) {
    setMessage('');
    try {
      await api.delete(`/cart/items/${productId}`);
      await loadCart();
    } catch (e) {
      setMessage('Remove failed.');
    }
  }

  useEffect(() => {
    loadCart();
  }, []);

  const total = items.reduce((sum, it) => sum + Number(it.product?.price || 0) * Number(it.quantity || 0), 0);

  return (
    <div>
      <div className="pageHeader">
        <h2>Cart</h2>
        <button className="btn" onClick={loadCart} type="button">
          Refresh
        </button>
      </div>

      {message ? <div className="alert">{message}</div> : null}

      {loading ? (
        <div className="muted">Loading...</div>
      ) : items.length === 0 ? (
        <div className="muted">Your cart is empty.</div>
      ) : (
        <div className="list">
          {items.map((it) => (
            <div className="listRow" key={it.id}>
              <div className="grow">
                <div className="cardTitle">{it.product?.name}</div>
                <div className="muted">
                  Price: ₹{it.product?.price} • Qty: {it.quantity}
                </div>
              </div>
              <button className="btn btnDanger" onClick={() => removeItem(it.product?.id)} type="button">
                Remove
              </button>
            </div>
          ))}
          <div className="totalRow">
            <div className="muted">Total</div>
            <div className="price">₹{total.toFixed(2)}</div>
          </div>
          <div className="muted" style={{ marginTop: 8 }}>
            Place order from the Orders page using <b>POST /orders</b> (this UI keeps it simple).
          </div>
        </div>
      )}
    </div>
  );
}

