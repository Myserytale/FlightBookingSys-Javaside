// src/components/FlightForm.js
import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getFlightById, createFlight, updateFlight } from '../services/flightService';

function FlightForm() {
    const { id } = useParams();
    const navigate = useNavigate();
    const isEditMode = !!id;

    const [flight, setFlight] = useState({
        destination: '',
        departureTime: '',
        airport: '',
        availableSeats: 0
    });

    const [loading, setLoading] = useState(isEditMode);
    const [error, setError] = useState('');

    useEffect(() => {
        if (isEditMode) {
            loadFlight(id);
        }
    }, [id, isEditMode]);

    const loadFlight = async (flightId) => {
        try {
            const data = await getFlightById(flightId);
            setFlight(data);
        } catch (error) {
            setError('Failed to load flight details');
            console.error(error);
        } finally {
            setLoading(false);
        }
    };

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFlight({
            ...flight,
            [name]: name === 'availableSeats' ? parseInt(value, 10) : value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            if (isEditMode) {
                await updateFlight(id, flight);
            } else {
                await createFlight(flight);
            }
            navigate('/');
        } catch (error) {
            setError('Error saving flight');
            console.error(error);
        }
    };

    if (loading) return <div className="text-center mt-5">Loading...</div>;

    return (
        <div className="container mt-4">
            <h2>{isEditMode ? 'Edit Flight' : 'Add New Flight'}</h2>
            {error && <div className="alert alert-danger">{error}</div>}

            <form onSubmit={handleSubmit}>
                <div className="mb-3">
                    <label htmlFor="destination" className="form-label">Destination</label>
                    <input
                        type="text"
                        className="form-control"
                        id="destination"
                        name="destination"
                        value={flight.destination}
                        onChange={handleChange}
                        required
                    />
                </div>

                <div className="mb-3">
                    <label htmlFor="departureTime" className="form-label">Departure Time</label>
                    <input
                        type="text"
                        className="form-control"
                        id="departureTime"
                        name="departureTime"
                        placeholder="YYYY-MM-DDTHH:MM"
                        value={flight.departureTime}
                        onChange={handleChange}
                        required
                    />
                </div>

                <div className="mb-3">
                    <label htmlFor="airport" className="form-label">Airport</label>
                    <input
                        type="text"
                        className="form-control"
                        id="airport"
                        name="airport"
                        value={flight.airport}
                        onChange={handleChange}
                        required
                    />
                </div>

                <div className="mb-3">
                    <label htmlFor="availableSeats" className="form-label">Available Seats</label>
                    <input
                        type="number"
                        className="form-control"
                        id="availableSeats"
                        name="availableSeats"
                        value={flight.availableSeats}
                        onChange={handleChange}
                        required
                        min="0"
                    />
                </div>

                <div className="d-flex gap-2">
                    <button type="submit" className="btn btn-primary">Save</button>
                    <button type="button" className="btn btn-secondary" onClick={() => navigate('/')}>Cancel</button>
                </div>
            </form>
        </div>
    );
}

export default FlightForm;