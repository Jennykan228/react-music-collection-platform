// src/App.tsx
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Header from './components/Header/Header';
import Dashboard from './components/Dashboard';
import './App.css';

// Temporary placeholder components (we'll build these next)


const Search: React.FC = () => (
  <div className="px-8 py-6">
    <h2 className="text-3xl font-bold text-spotify-white mb-8">Search</h2>
    <div className="mb-8">
      <h3 className="text-xl font-bold text-spotify-white mb-4">Browse all</h3>
      <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-4">
        {/* Genre cards */}
        {[
          { name: 'Pop', color: 'from-pink-500 to-pink-300' },
          { name: 'Hip-Hop', color: 'from-orange-500 to-orange-300' },
          { name: 'Rock', color: 'from-red-500 to-red-300' },
          { name: 'Jazz', color: 'from-blue-500 to-blue-300' },
          { name: 'Electronic', color: 'from-purple-500 to-purple-300' },
          { name: 'Country', color: 'from-green-500 to-green-300' },
          { name: 'R&B', color: 'from-indigo-500 to-indigo-300' },
          { name: 'Classical', color: 'from-gray-500 to-gray-300' }
        ].map((genre) => (
          <div key={genre.name} className={`relative h-32 rounded-lg bg-gradient-to-br ${genre.color} p-4 cursor-pointer hover:scale-105 transition-transform overflow-hidden`}>
            <h3 className="text-white font-bold text-xl">{genre.name}</h3>
            <div className="absolute -bottom-2 -right-2 w-20 h-20 bg-black bg-opacity-20 rounded-lg transform rotate-12"></div>
          </div>
        ))}
      </div>
    </div>
  </div>
);

const Library: React.FC = () => (
  <div className="px-8 py-6">
    <div className="flex items-center justify-between mb-8">
      <h2 className="text-3xl font-bold text-spotify-white">Your Library</h2>
      <button className="text-spotify-text hover:text-spotify-white transition-colors">
        <svg className="w-6 h-6" viewBox="0 0 24 24" fill="currentColor">
          <path d="M3 17v2h6v-2H3zM3 5v2h10V5H3zm10 16v-2h8v-2h-8v-2h-2v6h2zM7 9v2H3v2h4v2h2V9H7zm14 4v-2H11v2h10zm-6-4h2V7h4V5h-4V3h-2v6z"/>
        </svg>
      </button>
    </div>
    <div className="flex gap-2 mb-6">
      <button className="bg-spotify-green text-black px-4 py-2 rounded-full text-sm font-medium hover:scale-105 transition-transform">
        Recently played
      </button>
      <button className="bg-spotify-light-gray text-spotify-white px-4 py-2 rounded-full text-sm font-medium hover:bg-spotify-light-gray/80 transition-colors">
        Recently added
      </button>
    </div>
    <div className="text-spotify-text">
      <p>Your library content will appear here...</p>
    </div>
  </div>
);

const Upload: React.FC = () => (
  <div className="px-8 py-6">
    <h2 className="text-3xl font-bold text-spotify-white mb-8">Upload Content</h2>
    <div className="max-w-md mx-auto text-center">
      <div className="border-2 border-dashed border-spotify-text rounded-lg p-12 hover:border-spotify-green transition-colors">
        <div className="text-6xl mb-4">📹</div>
        <h3 className="text-spotify-white text-xl font-medium mb-2">Upload your videos</h3>
        <p className="text-spotify-text mb-4">Drag and drop your video files here</p>
        <button className="bg-spotify-green text-black px-6 py-3 rounded-full font-medium hover:scale-105 transition-transform">
          Choose Files
        </button>
      </div>
    </div>
  </div>
);

const App: React.FC = () => {
  return (
    <Router>
      <Header>
        <Routes>
          <Route path="/" element={<Dashboard />} />
          <Route path="/search" element={<Search />} />
          <Route path="/library" element={<Library />} />
          <Route path="/upload" element={<Upload />} />
        </Routes>
      </Header>
    </Router>
  );
}

export default App;