import { useState, useEffect } from 'react';
import type { TrackDto, ArtistDto, AlbumDto } from '../types/music.types';

// Helper: get greeting based on time of day
const getGreeting = (): string => {
  const hour = new Date().getHours();
  if (hour < 12) return 'Good morning';
  if (hour < 18) return 'Good afternoon';
  return 'Good evening';
};

// Helper: get best album image (or placeholder)
const getAlbumImage = (track: TrackDto, size: 'sm' | 'md' | 'lg' = 'md'): string => {
  const images = track.album?.images;
  if (!images || images.length === 0) return '';
  // Spotify returns [large, medium, small]
  if (size === 'sm') return images[images.length - 1]?.url ?? images[0].url;
  if (size === 'lg') return images[0]?.url ?? images[0].url;
  return images[1]?.url ?? images[0].url;
};

const getArtistImage = (artist: ArtistDto): string => {
  if (!artist.images || artist.images.length === 0) return '';
  return artist.images[1]?.url ?? artist.images[0].url;
};

const Dashboard = () => {
  const [trendingTracks, setTrendingTracks] = useState<TrackDto[]>([]);
  const [topArtists, setTopArtists] = useState<ArtistDto[]>([]);
  const [newReleases, setNewReleases] = useState<AlbumDto[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const fetchDashboardData = async () => {
      setLoading(true);
      setError(null);

      try {
        const [tracksRes, artistsRes, releasesRes] = await Promise.allSettled([
          fetch('/api/music/charts/top-tracks?limit=10'),
          fetch('/api/music/charts/top-artists?limit=10'),
          fetch('/api/music/charts/new-releases?limit=10'),
        ]);

        if (tracksRes.status === 'fulfilled' && tracksRes.value.ok) {
          setTrendingTracks(await tracksRes.value.json());
        }
        if (artistsRes.status === 'fulfilled' && artistsRes.value.ok) {
          setTopArtists(await artistsRes.value.json());
        }
        if (releasesRes.status === 'fulfilled' && releasesRes.value.ok) {
          setNewReleases(await releasesRes.value.json());
        }

        // If ALL failed, show error
        if (
          tracksRes.status === 'rejected' &&
          artistsRes.status === 'rejected' &&
          releasesRes.status === 'rejected'
        ) {
          setError('Failed to load dashboard data. Is the backend running?');
        }
      } catch (err) {
        console.error('Dashboard fetch error:', err);
        setError('Failed to connect to the server.');
      } finally {
        setLoading(false);
      }
    };

    fetchDashboardData();
  }, []);

  // ── Loading skeleton ──
  if (loading) {
    return (
      <div className="px-6 py-6">
        <div className="h-8 w-48 bg-spotify-light-gray rounded mb-6 animate-pulse" />
        <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-5 gap-6">
          {Array.from({ length: 5 }).map((_, i) => (
            <div key={i} className="bg-spotify-light-gray rounded-lg p-4 animate-pulse">
              <div className="w-full aspect-square bg-spotify-gray rounded-lg mb-4" />
              <div className="h-4 w-3/4 bg-spotify-gray rounded mb-2" />
              <div className="h-3 w-1/2 bg-spotify-gray rounded" />
            </div>
          ))}
        </div>
      </div>
    );
  }

  // ── Error state ──
  if (error && trendingTracks.length === 0 && topArtists.length === 0 && newReleases.length === 0) {
    return (
      <div className="px-6 py-6 flex flex-col items-center justify-center min-h-96">
        <svg className="w-16 h-16 text-spotify-text mb-4" viewBox="0 0 24 24" fill="currentColor">
          <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 15l-5-5 1.41-1.41L10 14.17l7.59-7.59L19 8l-9 9z"/>
        </svg>
        <h2 className="text-xl font-bold text-spotify-white mb-2">Something went wrong</h2>
        <p className="text-spotify-text mb-4">{error}</p>
        <button
          onClick={() => window.location.reload()}
          className="bg-spotify-white text-spotify-black px-6 py-2 rounded-full font-bold hover:scale-105 transition-transform"
        >
          Retry
        </button>
      </div>
    );
  }

  return (
    <div className="px-6 py-6">
      {/* Greeting */}
      <h1 className="text-3xl font-bold text-spotify-white mb-6">{getGreeting()}</h1>

      {/* ── Trending Tracks ── */}
      {trendingTracks.length > 0 && (
        <section className="mb-10">
          <div className="flex items-center justify-between mb-4">
            <h2 className="text-2xl font-bold text-spotify-white">Trending Songs</h2>
            <button className="text-spotify-text hover:text-spotify-white text-sm font-bold transition-colors">
              Show all
            </button>
          </div>
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 gap-6">
            {trendingTracks.map((track) => (
              <div
                key={track.id}
                className="bg-spotify-gray/60 hover:bg-spotify-light-gray rounded-lg p-4 group cursor-pointer transition-colors duration-300"
              >
                <div className="relative mb-4">
                  {getAlbumImage(track) ? (
                    <img
                      src={getAlbumImage(track)}
                      alt={track.album?.name ?? track.name}
                      loading="lazy"
                      className="w-full aspect-square object-cover rounded-md shadow-lg"
                    />
                  ) : (
                    <div className="w-full aspect-square bg-spotify-light-gray rounded-md flex items-center justify-center">
                      <svg className="w-12 h-12 text-spotify-text" viewBox="0 0 24 24" fill="currentColor">
                        <path d="M12 3v10.55c-.59-.34-1.27-.55-2-.55-2.21 0-4 1.79-4 4s1.79 4 4 4 4-1.79 4-4V7h4V3h-6z"/>
                      </svg>
                    </div>
                  )}
                  {/* Play button on hover */}
                  <button className="absolute bottom-2 right-2 w-12 h-12 bg-spotify-green rounded-full flex items-center justify-center opacity-0 group-hover:opacity-100 translate-y-2 group-hover:translate-y-0 transition-all duration-300 shadow-xl hover:scale-105 hover:bg-spotify-green-hover">
                    <svg className="w-5 h-5 text-black ml-0.5" viewBox="0 0 24 24" fill="currentColor">
                      <path d="M8 5v14l11-7z"/>
                    </svg>
                  </button>
                </div>
                <h3 className="text-spotify-white font-medium text-sm mb-1 truncate">{track.name}</h3>
                <p className="text-spotify-text text-xs truncate">
                  {track.artists?.map((a) => a.name).join(', ')}
                </p>
              </div>
            ))}
          </div>
        </section>
      )}

      {/* ── Top Artists ── */}
      {topArtists.length > 0 && (
        <section className="mb-10">
          <div className="flex items-center justify-between mb-4">
            <h2 className="text-2xl font-bold text-spotify-white">Popular Artists</h2>
            <button className="text-spotify-text hover:text-spotify-white text-sm font-bold transition-colors">
              Show all
            </button>
          </div>
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 gap-6">
            {topArtists.map((artist) => (
              <div
                key={artist.id}
                className="bg-spotify-gray/60 hover:bg-spotify-light-gray rounded-lg p-4 group cursor-pointer transition-colors duration-300"
              >
                <div className="relative mb-4">
                  {getArtistImage(artist) ? (
                    <img
                      src={getArtistImage(artist)}
                      alt={artist.name}
                      loading="lazy"
                      className="w-full aspect-square object-cover rounded-full shadow-lg"
                    />
                  ) : (
                    <div className="w-full aspect-square bg-spotify-light-gray rounded-full flex items-center justify-center">
                      <svg className="w-12 h-12 text-spotify-text" viewBox="0 0 24 24" fill="currentColor">
                        <path d="M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"/>
                      </svg>
                    </div>
                  )}
                  {/* Play button on hover */}
                  <button className="absolute bottom-2 right-2 w-12 h-12 bg-spotify-green rounded-full flex items-center justify-center opacity-0 group-hover:opacity-100 translate-y-2 group-hover:translate-y-0 transition-all duration-300 shadow-xl hover:scale-105 hover:bg-spotify-green-hover">
                    <svg className="w-5 h-5 text-black ml-0.5" viewBox="0 0 24 24" fill="currentColor">
                      <path d="M8 5v14l11-7z"/>
                    </svg>
                  </button>
                </div>
                <h3 className="text-spotify-white font-medium text-sm mb-1 truncate">{artist.name}</h3>
                <p className="text-spotify-text text-xs">Artist</p>
              </div>
            ))}
          </div>
        </section>
      )}

      {/* ── New Releases ── */}
      {newReleases.length > 0 && (
        <section className="mb-10">
          <div className="flex items-center justify-between mb-4">
            <h2 className="text-2xl font-bold text-spotify-white">New Releases</h2>
            <button className="text-spotify-text hover:text-spotify-white text-sm font-bold transition-colors">
              Show all
            </button>
          </div>
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 gap-6">
            {newReleases.map((album) => (
              <div
                key={album.id}
                className="bg-spotify-gray/60 hover:bg-spotify-light-gray rounded-lg p-4 group cursor-pointer transition-colors duration-300"
              >
                <div className="relative mb-4">
                  {album.images?.[0]?.url ? (
                    <img
                      src={album.images[1]?.url ?? album.images[0].url}
                      alt={album.name}
                      loading="lazy"
                      className="w-full aspect-square object-cover rounded-md shadow-lg"
                    />
                  ) : (
                    <div className="w-full aspect-square bg-spotify-light-gray rounded-md flex items-center justify-center">
                      <svg className="w-12 h-12 text-spotify-text" viewBox="0 0 24 24" fill="currentColor">
                        <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm0 14.5c-2.49 0-4.5-2.01-4.5-4.5S9.51 7.5 12 7.5s4.5 2.01 4.5 4.5-2.01 4.5-4.5 4.5zm0-5.5c-.55 0-1 .45-1 1s.45 1 1 1 1-.45 1-1-.45-1-1-1z"/>
                      </svg>
                    </div>
                  )}
                  {/* Play button on hover */}
                  <button className="absolute bottom-2 right-2 w-12 h-12 bg-spotify-green rounded-full flex items-center justify-center opacity-0 group-hover:opacity-100 translate-y-2 group-hover:translate-y-0 transition-all duration-300 shadow-xl hover:scale-105 hover:bg-spotify-green-hover">
                    <svg className="w-5 h-5 text-black ml-0.5" viewBox="0 0 24 24" fill="currentColor">
                      <path d="M8 5v14l11-7z"/>
                    </svg>
                  </button>
                </div>
                <h3 className="text-spotify-white font-medium text-sm mb-1 truncate">{album.name}</h3>
                <p className="text-spotify-text text-xs truncate">
                  {album.artists?.map((a) => a.name).join(', ')} · {album.release_date?.slice(0, 4)}
                </p>
              </div>
            ))}
          </div>
        </section>
      )}

      {/* Empty state — nothing loaded from any endpoint */}
      {trendingTracks.length === 0 && topArtists.length === 0 && newReleases.length === 0 && (
        <div className="flex flex-col items-center justify-center min-h-64 text-center">
          <svg className="w-16 h-16 text-spotify-text mb-4" viewBox="0 0 24 24" fill="currentColor">
            <path d="M12 3v10.55c-.59-.34-1.27-.55-2-.55-2.21 0-4 1.79-4 4s1.79 4 4 4 4-1.79 4-4V7h4V3h-6z"/>
          </svg>
          <h2 className="text-xl font-bold text-spotify-white mb-2">No music data yet</h2>
          <p className="text-spotify-text">Make sure the backend is running and Spotify API is configured.</p>
        </div>
      )}
    </div>
  );
};

export default Dashboard;