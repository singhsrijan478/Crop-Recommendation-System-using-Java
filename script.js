function getRecommendation() {

    const city = document.getElementById("city").value;
    const soil = document.getElementById("soil").value;

    const url = `http://localhost:8080/recommend?city=${city}&soil=${soil}`;

    fetch(url)
        .then(response => response.json())
        .then(data => {

            if (data.error) {
                document.getElementById("result").innerHTML =
                    `<p style="color:red;">Error: ${data.error}</p>`;
            } else {
                document.getElementById("result").innerHTML =
                    `<h3>🌾 Recommendation Result</h3>
                     <p><b>City:</b> ${data.city}</p>
                     <p><b>Temperature:</b> ${data.temperature} °C</p>
                     <p><b>Humidity:</b> ${data.humidity} %</p>
                     <p><b>Recommended Crop:</b> ${data.crop}</p>`;
            }
        })
        .catch(error => {
            document.getElementById("result").innerHTML =
                `<p style="color:red;">Failed to fetch data</p>`;
        });
}