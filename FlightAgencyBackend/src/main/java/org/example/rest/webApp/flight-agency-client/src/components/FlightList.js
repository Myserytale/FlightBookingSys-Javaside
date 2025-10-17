// src/components/FlightList.js
import React, { useState, useEffect } from 'react';
import { getAllFlights, deleteFlight } from '../services/flightService';
import FlightItem from './FlightItem';
import { Link } from 'react-router-dom';

function FlightList() {
    const [flights, setFlights] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        loadFlights();
    }, []);

    const loadFlights = async () => {
        try {
            const data = await getAllFlights();
            setFlights(data);
        } catch (error) {
            console.error('Error loading flights:', error);
        } finally {
            setLoading(false);
        }
    };

    const handleDelete = async (id) => {
        if (window.confirm('Are you sure you want to delete this flight?')) {
            try {
                await deleteFlight(id);
                setFlights(flights.filter(flight => flight.id !== id));
            } catch (error) {
                console.error('Error deleting flight:', error);
            }
        }
    };

    if (loading) return <div className="text-center mt-5">Loading flights...</div>;

    return (
        <div className="container mt-4">
            <div className="d-flex justify-content-between align-items-center mb-4">
                <h2>All Flights</h2>
                <Link to="/add" className="btn btn-primary">Add New Flight</Link>
            </div>

            {flights.length === 0 ? (
                <p>No flights available</p>
            ) : (
                <div className="row">
                    {flights.map(flight => (
                        <FlightItem
                            key={flight.id}
                            flight={flight}
                            onDelete={() => handleDelete(flight.id)}
                        />
                    ))}
                </div>
            )}
        </div>
    );
}

export default FlightList;