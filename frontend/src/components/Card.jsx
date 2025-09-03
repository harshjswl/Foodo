// src/components/UI.jsx
import React from 'react';

export const Card = ({ children, title }) => (
  <div className="w-full max-w-md bg-white rounded-2xl shadow-xl p-8 space-y-6">
    {title && (
      <h2 className="text-center text-3xl font-bold tracking-tight text-gray-800">
        {title}
      </h2>
    )}
    {children}
  </div>
);

export const Input = ({ id, name, type, placeholder, value, onChange, required = true }) => (
  <div>
    <label htmlFor={id} className="sr-only">
      {placeholder}
    </label>
    <input
      id={id}
      name={name}
      type={type}
      value={value}
      onChange={onChange}
      required={required}
      className="appearance-none rounded-lg relative block w-full px-4 py-3 border border-gray-300 placeholder-gray-500 text-gray-900 focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500"
      placeholder={placeholder}
    />
  </div>
);

export const Button = ({ children, type = 'submit', isLoading = false }) => (
  <button
    type={type}
    disabled={isLoading}
    className="group relative w-full flex justify-center py-3 px-4 border border-transparent text-sm font-semibold rounded-lg text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 disabled:bg-indigo-400 disabled:cursor-not-allowed"
  >
    {isLoading ? 'Processing...' : children}
  </button>
);
