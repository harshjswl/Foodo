// src/context/AuthContext.jsx
import React, { useState, useEffect, useContext, createContext } from 'react';
import apiClient from '../api';         
import authService from '../authService';

const AuthContext = createContext(null);

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [tokens, setTokens] = useState(() => {
    const storedTokens = localStorage.getItem('authTokens');
    return storedTokens ? JSON.parse(storedTokens) : null;
  });
  const [loading, setLoading] = useState(true);


  useEffect(() => {
    if (tokens) {
      apiClient.defaults.headers.common['Authorization'] = `Bearer ${tokens.accessToken}`;
      
      setUser({ email: 'user@example.com' });
    } else {
      delete apiClient.defaults.headers.common['Authorization'];
      setUser(null);
    }
    setLoading(false);
  }, [tokens]);

  const login = async (emailOrNumber, password) => {
    const data = await authService.login(emailOrNumber, password);
    setTokens(data);
    localStorage.setItem('authTokens', JSON.stringify(data));
  };

  const register = async (userData) => {
    const data = await authService.register(userData);
    setTokens(data);
    localStorage.setItem('authTokens', JSON.stringify(data));
  };

  const logout = () => {
    setTokens(null);
    localStorage.removeItem('authTokens');
  };

  const value = {
    user,
    tokens,
    login,
    register,
    logout,
    isAuthenticated: !!tokens,
  };

  return (
    <AuthContext.Provider value={value}>
      {!loading && children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => useContext(AuthContext);
