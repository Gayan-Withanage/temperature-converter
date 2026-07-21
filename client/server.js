const express = require('express');

const app = express();
const PORT = process.env.PORT || 3000;
const BACKEND_URL = process.env.BACKEND_URL || 'http://localhost:8080';
const API_KEY = process.env.API_KEY || 'SUPER-SECRET-DEV-KEY-123';

// Serve static files (index.html) from this folder
app.use(express.static(__dirname));
app.use(express.json());

// Proxy: convert + save (secured endpoint on the backend)
app.post('/api/convert', async (req, res) => {
    const { value, unit } = req.query;
    try {
        const response = await fetch(`${BACKEND_URL}/api/temperatures/convert?value=${value}&unit=${unit}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'X-API-KEY': API_KEY
            }
        });
        if (!response.ok) {
            const errText = await response.text();
            return res.status(response.status).json({ error: errText || 'Failed to communicate with Spring Boot' });
        }
        const data = await response.json();
        res.json(data);
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
});

// Proxy: safety check (open endpoint on the backend)
app.get('/api/safety-check', async (req, res) => {
    const { value, unit } = req.query;
    try {
        const response = await fetch(`${BACKEND_URL}/api/temperatures/safety-check?value=${value}&unit=${unit}`);
        const text = await response.text();
        res.send(text);
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
});

// Proxy: history (secured endpoint on the backend)
app.get('/api/history', async (req, res) => {
    try {
        const response = await fetch(`${BACKEND_URL}/api/temperatures/history`, {
            headers: { 'X-API-KEY': API_KEY }
        });
        if (!response.ok) {
            const errText = await response.text();
            return res.status(response.status).json({ error: errText });
        }
        const data = await response.json();
        res.json(data);
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
});

app.listen(PORT, () => {
    console.log(`Client server running at: http://localhost:${PORT}`);
    console.log(`Forwarding requests to backend at: ${BACKEND_URL}`);
});
