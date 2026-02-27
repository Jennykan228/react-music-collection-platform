// src/types/music.types.ts
// Matches the DTOs returned by the Spring Boot backend

export interface ImageDto {
  url: string;
  height: number;
  width: number;
}

export interface ArtistDto {
  id: string;
  name: string;
  genres: string[];
  popularity: number;
  external_urls: { spotify: string };
  images: ImageDto[];
}

export interface AlbumDto {
  id: string;
  name: string;
  artists: ArtistDto[];
  release_date: string;
  total_tracks: number;
  images: ImageDto[];
  external_urls: { spotify: string };
}

export interface TrackDto {
  id: string;
  name: string;
  artists: ArtistDto[];
  album: AlbumDto;
  duration_ms: number;
  preview_url: string | null;
  external_urls: { spotify: string };
  popularity: number;
  explicit: boolean;
  is_favorite: boolean;
  added_date: string | null;
}

export interface PlaylistDto {
  id: string;
  name: string;
  description: string;
  tracks: TrackDto[];
  created_date: string;
  updated_date: string;
  is_public: boolean;
  image_url: string | null;
}
