package com.musicTracks.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;

@Entity
@Table(name = "MusicTrackData")
public class MusicTracks {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	@Column(name = "title")
	private String title;
	@Column(name = "albumName")
	private String albumName;
	@Column(name = "Play_Count")
	private int playcount;
	@Column(name = "Release_date")
	private String releaseDate;

	@PrePersist
	protected void onCreate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String now = LocalDateTime.now(java.time.ZoneOffset.UTC).format(formatter);
		this.releaseDate = now;
	}

	public MusicTracks() {
		super();
	}

	public MusicTracks(String title, String albumName, int playcount, String releaseDate) {
		super();
		this.title = title;
		this.albumName = albumName;
		this.playcount = playcount;
		this.releaseDate = releaseDate;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAlbumName() {
		return albumName;
	}

	public void setAlbumName(String albumName) {
		this.albumName = albumName;
	}

	public int getPlaycount() {
		return playcount;
	}

	public void setPlaycount(int playcount) {
		this.playcount = playcount;
	}

	public String getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}

}
