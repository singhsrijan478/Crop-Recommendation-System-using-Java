# Smart Crop Recommendation System

## Overview

This project is a web-based application that recommends suitable crops based on real-time weather conditions and soil type. It uses a rule-based decision system combined with live data from a weather API to provide meaningful and explainable recommendations.

The system is designed to be simple, practical, and easy to use, while demonstrating core concepts of full-stack development using Java.

---

## Features

* Real-time weather data using OpenWeatherMap API
* Crop recommendation based on environmental conditions
* Rule-based decision-making system
* User-friendly web interface
* Backend-frontend integration using HTTP server

---

##  Tech Stack

* **Backend:** Java (HTTP Server)
* **Frontend:** HTML, CSS, JavaScript
* **API:** OpenWeatherMap
* **Data Handling:** JSON (org.json library)

---

## Project Structure

```
crop-recommendation-system/
│
├── backend/
│   ├── CropRecommendation.java
│   ├── WeatherService.java
│   ├── MainServer.java
│   └── json.jar
│
├── frontend/
│   ├── index.html
│   ├── style.css
│   ├── script.js
│
└── README.md
```

---

## Setup Instructions

### 1️. Clone the Repository

```
git clone https://github.com/your-username/crop-recommendation-system.git
cd crop-recommendation-system
```

---

### 2️. Backend Setup

* Navigate to backend folder:

```
cd backend
```

* Add your API key in `WeatherService.java`:

```
private static final String API_KEY = "YOUR_API_KEY_HERE";
```

* Compile:

```
javac -cp ".;json.jar" *.java
```

* Run server:

```
java -cp ".;json.jar" MainServer
```

---

### 3️. Frontend Setup

* Open `frontend/index.html` in your browser
* Enter city and soil type
* Click **Get Recommendation**

---

## Example Output

* **City:** Bhopal
* **Temperature:** 29°C
* **Humidity:** 26%
* **Recommended Crop:** Millet (Jowar/Bajra) – Ideal for hot and dry conditions

---

## Concepts Used

* API Integration
* JSON Parsing in Java
* Client-Server Architecture
* Rule-Based Decision System
* Full-Stack Development

---

## Known Limitations

* Uses predefined rules instead of machine learning
* Limited number of crops
* Depends on external API availability

---

## Future Improvements

* Add machine learning-based predictions
* Include more crop varieties
* Integrate real soil data
* Build a mobile application

---

## Author

* Srijan Singh
* VIT Bhopal University

---

## References

* OpenWeatherMap API
* Java Documentation
* JSON-Java Library

---
