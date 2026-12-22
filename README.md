# Assignment 2 — Playlist

## 1. What the program does

This Java program models a small music app with artists, songs, and playlists. An artist stores fixed information, while a song stores its artist, duration, play count, and like count. The demonstration uses my playlists `in the car`, `east songs`, and `everydays`, with the artists and track names selected for this version of the project.

### Demo artists

Ernar Aidar, Toregali Toreali, Kairat Nurtas, V $ X V, Скриптонит, Sadraddin, Miyagi & Эндшпиль, Рем Дигга, and Ulukmanapo are included in the artist list.

### Tracks used in the demo

- Miyagi & Эндшпиль — `Fire man`
- Рем Дигга — `Тринадцатый`
- Toregali Toreali — `Біртүрлі Қыз`
- Ulukmanapo — `Азиатская эстетика`
- Sadraddin — `Bolme`

### UML class diagram

![UML class diagram](docs/classes.png)

## 2. How to compile and run

Use Java 17 or newer. Open a terminal in the project root and run:

```bash
# On Windows, switch the terminal to UTF-8 so Kazakh/Cyrillic titles display correctly:
chcp 65001

javac -encoding UTF-8 -d out src/*.java
java -Dstdout.encoding=UTF-8 -cp out Main
java -Dstdout.encoding=UTF-8 -cp out LabTests
```

`Main` demonstrates the artists, songs, three playlists, shared song objects, playlist operations, and a defensive copy of the array. `LabTests` runs automated checks and prints the passed and failed totals.

## 3. Object relationships and encapsulation

### Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?

`Artist` is immutable: its fields are `private final`, and it has no setter methods. Returning the same `Artist` object is safe because its state cannot be changed through the returned reference. `getSongs()` returns a new array because an array is mutable. Returning the playlist's internal array would let other code replace, reorder, or clear the playlist's elements. The returned array is a shallow copy: it contains the same `Song` objects, which is needed because playlists can share songs.

### Why is the link between `Playlist` and `Song` an aggregation?

A `Song` can exist without a playlist, and the same `Song` object can belong to several playlists. A playlist only groups references to songs; it does not own their lifetime. This is aggregation.

### One bug and how it was fixed

I used AI to create a diagram, as doing it myself would have been difficult and time-consuming. I also used it to generate an attractive font for the README file, and there were times when I didn't understand the code structure, so I asked Gemini for help, and to get everything published on GitHub, I asked an AI for some help with the process.

## 4. AI use



## Project structure

```text
assignment 2 - oop
assignment2-playlist/
├── src/
│   ├── Artist.java
│   ├── Song.java
│   ├── Playlist.java
│   ├── Main.java
│   └── LabTests.java
├── docs/
│   ├── classes.png
│   └── screenshots/
├── README.md
└── .gitignore
```
