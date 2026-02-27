# 🎵 Music Store - React & Spring Boot

A modern music streaming application with **React 19**, **TypeScript**, **Tailwind CSS v4** and **Spring Boot**, integrated with **Spotify Web API**.

![React](https://img.shields.io/badge/React-19.2.0-61dafb?logo=react)
![TypeScript](https://img.shields.io/badge/TypeScript-5.9.3-blue?logo=typescript)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green?logo=springboot)
![Tailwind CSS](https://img.shields.io/badge/Tailwind%20CSS-4.2.0-38bdf8?logo=tailwindcss)

## ✨ Features

- **Music Discovery** - Trending songs, top artists, new releases
- **Search** - Find tracks, artists, albums via Spotify API
- **Favorites Management** - Save tracks and manage playlists
- **Video Upload** - Upload videos with thumbnail support
- **Responsive Design** - Spotify-inspired dark theme UI

## 🛠 Tech Stack

**Frontend:** React 19, TypeScript, Tailwind CSS v4, Vite  
**Backend:** Spring Boot 3.x, H2 Database, Spotify Web API, Maven

## 🚀 Quick Start

### Prerequisites
- **Node.js** (v18+)
- **Java** (v17+)  
- **Spotify Developer Account**

### Setup

1. **Backend:**
   ```bash
   cd AngularSpringBootBackend
   # Configure Spotify API credentials in application.properties
   ./mvnw spring-boot:run
   ```

2. **Frontend:**
   ```bash
   cd reactMusicfrontEnd
   npm install
   npm run dev
   ```

3. **Access:**
   - Frontend: `http://localhost:5173`
   - Backend API: `http://localhost:8081`
   - H2 Console: `http://localhost:8081/h2-console`

## 🔗 Key API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/music/search` | Search tracks, artists, albums |
| GET | `/api/music/charts/top-tracks` | Trending tracks |
| GET | `/api/music/charts/top-artists` | Popular artists |
| GET | `/api/music/favorites` | User favorites |
| POST | `/api/music/favorites` | Add to favorites |
| POST | `/api/videos/upload` | Upload videos |
| GET | `/api/test/health` | Health check |

## 📁 Project Structure

```
├── reactMusicfrontEnd/          # React Frontend
│   ├── src/components/          # React Components  
│   ├── src/types/              # TypeScript interfaces
│   └── package.json            # Dependencies
├── AngularSpringBootBackend/    # Spring Boot Backend
│   ├── src/main/java/          # Java source
│   └── pom.xml                 # Maven config
└── README.md
```

---

**Built with ❤️ using React, Spring Boot & Spotify API**
