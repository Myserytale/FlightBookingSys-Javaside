// src/services/flightService.js
import axios from 'axios';

const API_URL = 'http://localhost:8080/api/flights';

export const getAllFlights = async () => {
    const response = await axios.get(API_URL);
    return response.data;
};

export const getFlightById = async (id) => {
    const response = await axios.get(`${API_URL}/${id}`);
    return response.data;
};

export const createFlight = async (flight) => {
    const response = await axios.post(API_URL, flight);
    return response.data;
};

export const updateFlight = async (id, flight) => {
    const response = await axios.put(`${API_URL}/${id}`, flight);
    return response.data;
};

export const deleteFlight = async (id) => {
    await axios.delete(`${API_URL}/${id}`);
    return id;
};