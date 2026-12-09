# Weather Tracker

A Java desktop app that searches a city, shows its weather and country info, and keeps a history of every search.

## Features
- Search any city (handles spaces and cities that don't exist)
- Current temperature and windspeed
- Country info: name, population, capital, and flag
- Search history saved in SQLite and shown in a table
- Clear history button
- Modern Swing GUI with hover effects

## How it works
1. Geocoding API (Open-Meteo): city name -> latitude, longitude, country code
2. Weather API (Open-Meteo): latitude, longitude -> temperature, windspeed
3. REST Countries API: country code -> country info and flag
4. SQLite: every search is saved, then shown in the table

## Tech used
Java, Swing, SQLite, Maven, Jackson (JSON), Java HttpClient

## Setup
1. Get a free API key at restcountries.com
2. Set an environment variable named COUNTRY_KEY with your key
3. Run WeatherGUI

The key is read with System.getenv("COUNTRY_KEY"), so it is never written in the code.