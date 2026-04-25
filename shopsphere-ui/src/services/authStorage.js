const STORAGE_KEY = 'shopsphere_user';

export function getStoredUser() {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    return raw ? JSON.parse(raw) : null;
  } catch {
    return null;
  }
}

export function setStoredUser(user) {
  // Store only what the UI needs (beginner-friendly).
  const safeUser = user ? { name: user.name, email: user.email } : null;
  localStorage.setItem(STORAGE_KEY, JSON.stringify(safeUser));
  return safeUser;
}

export function clearStoredUser() {
  localStorage.removeItem(STORAGE_KEY);
}

