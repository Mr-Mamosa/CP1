const express = require('express');
const app = express();
app.use(express.json());

const USD_RATE = 83.0; // [cite: 35]

app.get('/convert', (req, res) => {
    const to = req.query.to?.toLowerCase(); // [cite: 37]
    const amount = parseFloat(req.query.amount); // [cite: 38]

    let output;
    if (to === "usd") {
        output = amount / USD_RATE; // [cite: 48]
    } else {
        output = amount * USD_RATE; // [cite: 43]
    }

    // Remove the from this line:
    res.json({ from: amount, to: output }); // [cite: 49, 52]
});

app.listen(3000, () => {
    console.log("Currency service running on http://localhost:3000"); // [cite: 56]
});

// java -cp "/home/adnan/IdeaProjects/CurrConverter/target/classes:/home/adnan/.m2/repository/org/json/json/20231013/json-20231013.jar" org.example.Main
