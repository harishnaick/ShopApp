import { useEffect, useState } from 'react';
import api from '../services/api';

export default function OrdersPage() {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [message, setMessage] = useState('');

  async function loadOrders() {
    setLoading(true);
    setMessage('');
    try {
      const res = await api.get('/orders');
      setOrders(res.data || []);
    } catch (e) {
      setMessage('Failed to load orders. Please login first.');
      setOrders([]);
    } finally {
      setLoading(false);
    }
  }

  async function placeOrder() {
    setMessage('');
    try {
      const res = await api.post('/orders');
      setMessage(`Order placed. Order ID: ${res.data?.id}`);
      await loadOrders();
    } catch (e) {
      setMessage('Place order failed. Make sure your cart has items and you are logged in.');
    }
  }

  async function deleteOrder(orderId) {
    setMessage('');
    try {
      await api.delete(`/orders/${orderId}`);
      setMessage(`Order deleted.`);
      await loadOrders();
    } catch (e) {
      setMessage('Delete failed. Only CREATED orders can be deleted.');
    }
  }

  useEffect(() => {
    loadOrders();
  }, []);

  return (
    <div>
      <div className="pageHeader">
        <h2>Orders</h2>
        <div className="row">
          <button className="btn" onClick={placeOrder} type="button">
            Place Order
          </button>
          <button className="btn btnSecondary" onClick={loadOrders} type="button">
            Refresh
          </button>
        </div>
      </div>

      {message ? <div className="alert">{message}</div> : null}

      {loading ? (
        <div className="muted">Loading...</div>
      ) : orders.length === 0 ? (
        <div className="muted">No orders yet.</div>
      ) : (
        <div className="list">
          {orders.map((o, idx) => (
            <div className="listRow" key={o.id}>
              <div className="grow">
                <div className="cardTitle">Order #{idx + 1}</div>
                <div className="muted">
                  ID: {o.id} • Total: ₹{o.totalPrice} • Status: {o.status}
                </div>
              </div>
              {o.status === 'CREATED' ? (
                <button className="btn btnDanger" onClick={() => deleteOrder(o.id)} type="button">
                  Delete
                </button>
              ) : null}
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

