import axios from 'axios';

// Reusable axios instance for the whole app.
// Important: withCredentials=true sends/receives the JSESSIONID cookie (session login).
axios.defaults.withCredentials = true;

const api = axios.create({
  baseURL: 'http://localhost:8082',
  withCredentials: true,
});

export default api;

