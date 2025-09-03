import apiClient from './api';  

const authService = {
  login: async (emailOrNumber, password) => {
    const response = await apiClient.post('/auth/login', { emailOrNumber, password });
    return response.data;
  },

  register: async (userData) => {
    const response = await apiClient.post('/auth/register', userData);
    return response.data;
  },
};

export default authService;
