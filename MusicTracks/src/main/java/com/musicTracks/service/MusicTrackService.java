package com.musicTracks.service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.musicTracks.entity.MusicTracks;
import com.musicTracks.repository.MusicTrackRepository;

@Service
public class MusicTrackService {
	@Autowired
	private MusicTrackRepository musictrackrepository;

	public MusicTrackService(MusicTrackRepository musictrackrepository) {
		this.musictrackrepository = musictrackrepository;
	}

	public MusicTracks createMusicTrack(MusicTracks musicTrack) {
		return musictrackrepository.save(musicTrack);
	}

	public List<MusicTracks> getAllAlbums() {
		return musictrackrepository.findAll();
	}

	public MusicTracks getAlbumById(Long id) {
		Optional<MusicTracks> optionalTracks = musictrackrepository.findById(id);
		return optionalTracks.orElse(null);
	}

	public List<MusicTracks> getAllAlbumsSorted() {
		return musictrackrepository.findAll().stream().sorted(Comparator.comparingLong(MusicTracks::getId)).toList();
	}

	public void deleteByTrack(Long id) {
		musictrackrepository.deleteById(id);
	}
}
