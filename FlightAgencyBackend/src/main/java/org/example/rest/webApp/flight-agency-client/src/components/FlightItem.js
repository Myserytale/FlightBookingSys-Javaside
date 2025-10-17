// src/components/FlightItem.js
import React from 'react';
import { Link } from 'react-router-dom';

function FlightItem({ flight, onDelete }) {
    return (
        <div className="col-md-4 mb-4">
            <div className="card">
                <div className="card-body">
                    <h5 className="card-title">{flight.destination}</h5>
                    <p className="card-text">
                        <strong>Departure:</strong> {flight.departureTime}<br/>
                        <strong>Airport:</strong> {flight.airport}<br/>
                        <strong>Available Seats:</strong> {flight.availableSeats}
                    </p>
                    <div className="d-flex justify-content-between">
                        <Link to={`/edit/${flight.id}`} className="btn btn-primary">Edit</Link>
                        <button onClick={onDelete} className="btn btn-danger">Delete</button>
                    </div>
                </div>
            </div>
        </div>
    );
}

export default FlightItem;