package com.musicTracks.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.musicTracks.entity.MusicTracks;
import com.musicTracks.service.MusicTrackService;

@RestController
@RequestMapping("music/plateform/v1/tracks")
public class MusicTracksController {

	@Autowired
	private MusicTrackService musictrackService;

	public MusicTracksController(MusicTrackService musictrackService) {
		this.musictrackService = musictrackService;
	}

	@PostMapping
	public ResponseEntity<MusicTracks> createRecord(@RequestBody MusicTracks musicTracks) {
		MusicTracks musictTracks = musictrackService.createMusicTrack(musicTracks);
		return ResponseEntity.status(HttpStatus.CREATED).body(musicTracks);
	}

	@GetMapping
	public ResponseEntity<List<MusicTracks>> getAllRecords() {
		return ResponseEntity.status(HttpStatus.OK).body(musictrackService.getAllAlbums());
	}

	@GetMapping("/sorted")
	public ResponseEntity<List<MusicTracks>> getAllSortedRecords() {
		return ResponseEntity.status(HttpStatus.OK).body(musictrackService.getAllAlbumsSorted());
	}

	@DeleteMapping("/{trackId}")
	public ResponseEntity<?> deleterecords(@PathVariable long trackId) {
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	@GetMapping("/{id}")
	public ResponseEntity<MusicTracks> getRecordById(@PathVariable Long id) {
		return ResponseEntity.of(Optional.of(musictrackService.getAlbumById(id)));
	}
}
