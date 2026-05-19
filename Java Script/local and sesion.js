import React, { useState, useEffect } from 'react';

const App = () => {
    // 1. Set up state to hold the data from local and session storage
    const [localName, setLocalName] = useState('');
    const [sessionName, setSessionName] = useState('');

    // 2. Use useEffect to save data and retrieve it once the component mounts
    useEffect(() => {
        // Correctly set the items using setItem()
        localStorage.setItem('name', 'Ganesh');
        sessionStorage.setItem('name', 'Nani');

        // Retrieve the items and update the component's state
        const storedLocalName = localStorage.getItem('name');
        const storedSessionName = sessionStorage.getItem('name');

        setLocalName(storedLocalName);
        setSessionName(storedSessionName);
    }, []); // The empty dependency array ensures this runs only once

    return (
        <div>
            <center>
                <h1>Home page</h1>
                <h2>localStorage: {localName}</h2>
                <h2>SessionStorage: {sessionName}</h2>
            </center>
        </div>
    );
};

export default App;