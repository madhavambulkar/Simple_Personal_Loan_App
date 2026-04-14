import { createContext, useContext, useMemo, useState } from 'react';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [token, setToken] = useState(() => localStorage.getItem('loan_token'));
  const [user, setUser] = useState(() => {
    const raw = localStorage.getItem('loan_user');
    return raw ? JSON.parse(raw) : null;
  });

  function saveSession(authResponse) {
    const nextUser = {
      id: authResponse.userId,
      name: authResponse.name,
      email: authResponse.email,
    };
    localStorage.setItem('loan_token', authResponse.token);
    localStorage.setItem('loan_user', JSON.stringify(nextUser));
    setToken(authResponse.token);
    setUser(nextUser);
  }

  function logout() {
    localStorage.removeItem('loan_token');
    localStorage.removeItem('loan_user');
    setToken(null);
    setUser(null);
  }

  const value = useMemo(() => ({ token, user, saveSession, logout }), [token, user]);
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  return useContext(AuthContext);
}
