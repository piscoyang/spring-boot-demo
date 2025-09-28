import React, { useEffect, useState } from 'react';
import './App.css';

/**
 * Main App component.
 * Fetches greeting from backend and displays it beautifully.
 */
function App() {
  // State to hold the greeting message
  const [greeting, setGreeting] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  // Fetch greeting from backend when component mounts
  useEffect(() => {
    fetch('http://localhost:3000/greet')
      .then(response => {
        if (!response.ok) throw new Error('Network response was not ok');
        return response.text();
      })
      .then(data => {
        setGreeting(data);
        setLoading(false);
      })
      .catch(err => {
        setError('Could not fetch greeting from backend.');
        setLoading(false);
      });
  }, []);

  return (
    <div className="container">
      <h1>Spring Boot Demo Frontend</h1>
      {loading ? (
        <p className="info">Loading...</p>
      ) : error ? (
        <p className="error">{error}</p>
      ) : (
        <div className="greeting-box">
          <span role="img" aria-label="wave" className="wave">👋</span>
          <p className="greeting">{greeting}</p>
        </div>
      )}
      <footer>
        <p>Made with <span role="img" aria-label="heart">❤️</span> using React & Spring Boot</p>
      </footer>
    </div>
  );
}

export default App;
