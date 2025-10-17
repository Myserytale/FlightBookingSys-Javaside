// src/App.js
import React from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import 'bootstrap/dist/css/bootstrap.min.css';
import FlightList from './components/FlightList';
import FlightForm from './components/FlightForm';

function App() {
  return (
      <BrowserRouter>
        <nav className="navbar navbar-dark bg-primary">
          <div className="container">
            <span className="navbar-brand mb-0 h1">Flight Agency</span>
          </div>
        </nav>
        <div className="container py-4">
          <Routes>
            <Route path="/" element={<FlightList />} />
            <Route path="/add" element={<FlightForm />} />
            <Route path="/edit/:id" element={<FlightForm />} />
          </Routes>
        </div>
      </BrowserRouter>
  );
}

export default App;