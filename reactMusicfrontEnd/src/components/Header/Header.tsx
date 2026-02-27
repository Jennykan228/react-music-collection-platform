// src/components/Header/Header.tsx
import { useState, useEffect } from 'react';
import { Link, useLocation } from 'react-router-dom';

type SystemStatus = 'checking' | 'online' | 'offline';

interface HeaderProps {
  children?: React.ReactNode;
}

const Header: React.FC<HeaderProps> = ({ children }) => {
  const [systemStatus, setSystemStatus] = useState<SystemStatus>('checking');
  const [searchQuery, setSearchQuery] = useState<string>('');
  const location = useLocation();

  // Check system health
  const checkSystemHealth = async (): Promise<void> => {
    try {
      const response = await fetch('/api/test/health');
      if (response.ok) {
        setSystemStatus('online');
      } else {
        setSystemStatus('offline');
      }
    } catch (error) {
      console.error('Health check failed:', error);
      setSystemStatus('offline');
    }
  };

  useEffect(() => {
    checkSystemHealth();
    const interval = setInterval(checkSystemHealth, 30000);
    return () => clearInterval(interval);
  }, []);

  const isActiveRoute = (path: string): boolean => {
    return location.pathname === path;
  };

  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault();
    if (searchQuery.trim()) {
      // Navigate to search with query - we'll implement this later
      console.log('Searching for:', searchQuery);
    }
  };

  return (
    <div className="flex flex-col h-screen bg-spotify-black text-spotify-white overflow-hidden">
      {/* ── Top Navigation Bar (full-width, like Spotify's global-nav-bar) ── */}
      <header className="flex items-center gap-6 px-4 flex-shrink-0 bg-spotify-black" style={{ height: '64px' }}>
        {/* Logo */}
        <Link to="/" className="flex border-0 items-center gap-2 text-spotify-white hover:text-spotify-green transition-colors no-underline flex-shrink-0 mr-2">
          <span className="text-2xl">🎵</span>
          <span className="text-base font-bold whitespace-nowrap">Music Store</span>
        </Link>

        {/* Home Button (icon-only pill) */}
        <Link
          to="/"
          aria-label="Home"
          className={`w-12 h-12 rounded-full flex items-center justify-center flex-shrink-0 transition-colors no-underline ${
            isActiveRoute('/') ? 'bg-spotify-light-gray text-spotify-white' : 'bg-spotify-gray text-spotify-text hover:text-spotify-white'
          }`}
        >
          <svg viewBox="0 0 24 24" fill="currentColor" className="w-6 h-6">
            <path d="M13.5 1.515a3 3 0 0 0-3 0L3 5.845a2 2 0 0 0-1 1.732V21a1 1 0 0 0 1 1h6a1 1 0 0 0 1-1v-6h4v6a1 1 0 0 0 1 1h6a1 1 0 0 0 1-1V7.577a2 2 0 0 0-1-1.732z"/>
          </svg>
        </Link>

        {/* Search Bar — Spotify approach: input IS the pill, icons are absolutely positioned */}
        <div className="flex-4 max-w-2xl w-full  p-0 relative">
          <form onSubmit={handleSearch} role="search" className="relative">

            {/* Search icon — absolute left, 12px from edge, centered vertically */}
            <button
              type="submit"
              aria-label="Search"
              tabIndex={-1}
              className="absolute left-3 p-0 top-1/2 -translate-y-1/2 z-10 flex items-center justify-center text-spotify-text hover:text-spotify-white transition-[color] duration-220 ease-in outline-none bg-transparent border-0 cursor-pointer"
            >
              <svg viewBox="0 0 24 24" fill="currentColor" className="w-6 h-6">
                <path d="M10.533 1.279c-5.18 0-9.407 4.14-9.407 9.279s4.226 9.279 9.407 9.279c2.234 0 4.29-.77 5.907-2.058l4.353 4.353a1 1 0 1 0 1.414-1.414l-4.353-4.353c1.289-1.618 2.058-3.673 2.058-5.907 0-5.139-4.226-9.279-9.407-9.279zm-7.407 9.279c0-4.006 3.302-7.28 7.407-7.28s7.407 3.274 7.407 7.28-3.302 7.279-7.407 7.279-7.407-3.273-7.407-7.28z"/>
              </svg>
            </button>

            {/* Input — the pill itself: has bg, rounded-full, box-shadow; large padding for icon space */}
            <input
              type="text"
              role="combobox"
              placeholder="What do you want to play?"
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
              spellCheck={false}
              className="w-full h-12 rounded-full bg-spotify-elevated-base text-spotify-white pl-14 pr-20 placeholder:text-spotify-text placeholder:overflow-ellipsis border-0 outline-none appearance-none cursor-pointer shadow-none hover:bg-spotify-elevated-highlight hover:shadow-[inset_0_0_0_1px_rgba(255,255,255,0.1)] focus:bg-spotify-elevated-highlight focus:shadow-[inset_0_0_0_2px_#fff] focus:cursor-text transition-[box-shadow,background-color,color] duration-220 ease-in"
            />

            {/* Trailing: divider + Browse icon — absolute right, 12px from edge */}
            <div className="absolute right-3 top-1/2 -translate-y-1/2 flex items-center">
              <div className="flex items-center border-l border-[#727272] pl-3 pr-1">
                <button
                  type="button"
                  aria-label="Browse"
                  className="flex items-center justify-center text-spotify-text hover:text-spotify-white transition-[color] duration-220 ease-in outline-none bg-transparent border-0 cursor-pointer"
                >
                  <svg viewBox="0 0 24 24" fill="currentColor" className="w-6 h-6">
                    <path d="M15 15.5c0 1.105-1.343 2-3 2s-3-.895-3-2 1.343-2 3-2 3 .895 3 2"/>
                    <path d="M1.513 9.37A1 1 0 0 1 2.291 9h19.418a1 1 0 0 1 .979 1.208l-2.339 11a1 1 0 0 1-.978.792H4.63a1 1 0 0 1-.978-.792l-2.339-11a1 1 0 0 1 .201-.837zM3.525 11l1.913 9h13.123l1.913-9zM4 2a1 1 0 0 1 1-1h14a1 1 0 0 1 1 1v4h-2V3H6v3H4z"/>
                  </svg>
                </button>
              </div>
            </div>

          </form>
        </div>

        {/* Right Actions: System Status + Auth buttons (Spotify-accurate styles) */}
        <div className="flex-auto w-60 items-center gap-4 justify-end  md:flex">
        {/* <div className="flex-1/6 items-center gap-2 justify-end hidden md:flex"> */}
          {/* System Status dot */}
          <div className="flex items-center gap-1.5 mr-3">
            <div className={`w-2 h-2 rounded-full flex-shrink-0 ${
              systemStatus === 'online' ? 'bg-spotify-green' :
              systemStatus === 'offline' ? 'bg-red-500' : 'bg-yellow-500'
            }`} />
            <span className="text-xs text-spotify-text hidden lg:inline">
              {systemStatus === 'online' ? 'Online' : systemStatus === 'offline' ? 'Offline' : 'Checking...'}
            </span>
          </div>

          {/* Sign up — tertiary text button: no background, small-bold (14px/700), pl-2 extra padding */}
          <button
            data-testid="signup-button"
            className="bg-transparent border-0 cursor-pointer text-spotify-white text-sm font-bold pl-2 pr-4 py-2 whitespace-nowrap hover:text-white transition-colors outline-none"
          >
            Sign up
          </button>

          {/* Log in — primary pill: white bg, black text, medium size, hover #f0f0f0, active #c7c7c7 */}
          <button
            data-testid="login-button"
            className="bg-white text-black text-base font-bold rounded-full px-7 py-2 min-h-8 border-0 cursor-pointer whitespace-nowrap hover:bg-[#f0f0f0] active:bg-[#c7c7c7] transition-[background-color,transform] duration-[220ms] ease-in"
          >
            Log in
          </button>
        </div>
      </header>

      {/* ── Below-header: Sidebar + Main content ── */}
      <div className="flex flex-1 overflow-hidden gap-2 p-2 pt-0">
        {/* Left Sidebar — Library only */}
        <div className="w-72 flex flex-col flex-shrink-0">
          <div className="bg-spotify-gray rounded-lg flex flex-col flex-1 overflow-hidden">
            {/* Library Header */}
            <div className="flex items-center justify-between px-4 pt-4 pb-2">
              <button className="flex items-center gap-2 text-spotify-text hover:text-spotify-white transition-colors text-sm font-bold">
                <svg className="w-5 h-5" viewBox="0 0 24 24" fill="currentColor">
                  <path d="M3 22a1 1 0 0 1-1-1V3a1 1 0 0 1 2 0v18a1 1 0 0 1-1 1zM15.5 2.134A1 1 0 0 0 14 3v18a1 1 0 0 0 1.5.866l8-9a1 1 0 0 0 0-1.732l-8-9zM16 19.798V4.202L22.798 12 16 19.798z"/>
                </svg>
                Your Library
              </button>
              {/* Create button (icon + label, like Spotify) */}
              <button className="flex items-center gap-1.5 text-spotify-text hover:text-spotify-white hover:bg-spotify-light-gray px-3 py-1.5 rounded-full transition-colors text-sm font-bold">
                <svg viewBox="0 0 16 16" fill="currentColor" className="w-4 h-4">
                  <path d="M15.25 8a.75.75 0 0 1-.75.75H8.75v5.75a.75.75 0 0 1-1.5 0V8.75H1.5a.75.75 0 0 1 0-1.5h5.75V1.5a.75.75 0 0 1 1.5 0v5.75h5.75a.75.75 0 0 1 .75.75"/>
                </svg>
                Create
              </button>
            </div>

            {/* Library Items */}
            <nav className="flex-1 overflow-y-auto px-2 pb-2">
              <ul className="space-y-1">
                <li>
                  <Link
                    to="/library"
                    className={`flex items-center gap-3 px-3 py-2 rounded-md text-sm transition-colors hover:bg-spotify-light-gray no-underline ${
                      isActiveRoute('/library') ? 'bg-spotify-light-gray text-spotify-white' : 'text-spotify-text hover:text-spotify-white'
                    }`}
                  >
                    <div className="w-10 h-10 bg-gradient-to-br from-purple-700 to-blue-500 rounded flex items-center justify-center flex-shrink-0">
                      <svg className="w-5 h-5 text-white" viewBox="0 0 24 24" fill="currentColor">
                        <path d="M12 21.593c-5.63-5.539-11-10.297-11-14.402 0-3.791 3.068-5.191 5.281-5.191 1.312 0 4.151.501 5.719 4.457 1.59-3.968 4.464-4.447 5.726-4.447 2.54 0 5.274 1.621 5.274 5.181 0 4.069-5.136 8.625-11 14.402z"/>
                      </svg>
                    </div>
                    <div className="min-w-0">
                      <div className="font-medium text-spotify-white truncate">Liked Songs</div>
                      <div className="text-xs text-spotify-text truncate">Playlist</div>
                    </div>
                  </Link>
                </li>
                <li>
                  <Link
                    to="/upload"
                    className={`flex items-center gap-3 px-3 py-2 rounded-md text-sm transition-colors hover:bg-spotify-light-gray no-underline ${
                      isActiveRoute('/upload') ? 'bg-spotify-light-gray text-spotify-white' : 'text-spotify-text hover:text-spotify-white'
                    }`}
                  >
                    <div className="w-10 h-10 bg-spotify-light-gray rounded flex items-center justify-center flex-shrink-0">
                      <svg className="w-5 h-5 text-spotify-text" viewBox="0 0 24 24" fill="currentColor">
                        <path d="M19 13h-6v6h-2v-6H5v-2h6V5h2v6h6v2z"/>
                      </svg>
                    </div>
                    <div className="min-w-0">
                      <div className="font-medium text-spotify-white truncate">Upload Content</div>
                      <div className="text-xs text-spotify-text truncate">Add your videos</div>
                    </div>
                  </Link>
                </li>
              </ul>
            </nav>
          </div>
        </div>

        {/* Main Content */}
        <main className="flex-1 overflow-y-auto bg-spotify-dark rounded-lg min-w-0">
          {children}
        </main>
      </div>
    </div>
  );
};

export default Header;