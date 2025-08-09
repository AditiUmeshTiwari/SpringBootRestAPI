package com.musicTracks.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.musicTracks.entity.MusicTracks;

public interface MusicTrackRepository extends JpaRepository<MusicTracks, Long>{

}
