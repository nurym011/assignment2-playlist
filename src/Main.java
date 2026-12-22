public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists ===");

        // Artist objects are shared by their songs and never change.
        // Debut years are 0 because they were not provided in the reference images.
        Artist ernarAidar = new Artist("Ernar Aidar", "pop", 0);
        Artist toregaliToreali = new Artist("Toregali Toreali", "Kazakh pop", 0);
        Artist kairatNurtas = new Artist("Kairat Nurtas", "Kazakh pop", 0);
        Artist vxsV = new Artist("V $ X V", "hip-hop", 0);
        Artist skriptonit = new Artist("Скриптонит", "hip-hop", 0);
        Artist sadraddin = new Artist("Sadraddin", "pop", 0);
        Artist miyagiEndshpil = new Artist("Miyagi & Эндшпиль", "hip-hop", 0);
        Artist remDigga = new Artist("Рем Дигга", "hip-hop", 0);
        Artist ulukmanapo = new Artist("Ulukmanapo", "hip-hop", 0);
        Artist unknownArtist = new Artist(null, null, 0);

        System.out.println(ernarAidar);
        System.out.println(toregaliToreali);
        System.out.println(kairatNurtas);
        System.out.println(vxsV);
        System.out.println(skriptonit);
        System.out.println(sadraddin);
        System.out.println(miyagiEndshpil);
        System.out.println(remDigga);
        System.out.println(ulukmanapo);
        System.out.println(unknownArtist);

        System.out.println("\n=== Songs, including invalid input ===");
        Song fireMan = new Song("Fire man", miyagiEndshpil, 0);
        Song trinadtsatyi = new Song("Тринадцатый", remDigga, 0);
        Song birturliQyz = new Song("Странная девушка", toregaliToreali, 0);
        Song msJackson = new Song("Ms Jackson", unknownArtist, 0);
        Song aziatskayaEstetika = new Song("Азиатская эстетика", ulukmanapo, 0);
        Song qaitaOral = new Song("Qaita oral", vxsV, 0);
        Song tancuy = new Song("Танцуй", skriptonit, 0);
        Song bolme = new Song("Bolme", sadraddin, 182);
        Song nameSong = new Song("nurym", sadraddin, 0);

        Artist invalidArtist = new Artist(null, "   ", 1800);
        Song invalidSong = new Song("   ", null, -10);

        System.out.println(fireMan);
        System.out.println(trinadtsatyi);
        System.out.println(birturliQyz);
        System.out.println(msJackson);
        System.out.println(aziatskayaEstetika);
        System.out.println(qaitaOral);
        System.out.println(tancuy);
        System.out.println(bolme);
        System.out.println(nameSong);

        System.out.println("\n=== Playlists ===");
        Playlist vCar = new Playlist("in the car", 6);
        Playlist east = new Playlist("east songs", 6);
        Playlist everydays = new Playlist("everydays", 6);

        vCar.add(fireMan);
        vCar.add(birturliQyz);
        vCar.add(aziatskayaEstetika);
        vCar.add(bolme);

        east.add(qaitaOral);
        east.add(aziatskayaEstetika);
        east.add(msJackson);
        east.add(tancuy);

        everydays.add(trinadtsatyi);
        everydays.add(bolme);
        everydays.add(nameSong);
        everydays.add(fireMan);


        vCar.playAll();
        vCar.playAll();
        east.playAll();
        everydays.playAll();

        fireMan.like();
        fireMan.like();
        aziatskayaEstetika.like();
        bolme.like();
        tancuy.like();

        System.out.println("\n=== Shared song object proof ===");
        System.out.println("Азиатская эстетика plays in v car: " + vCar.get(2).getPlays());
        System.out.println("Азиатская эстетика plays in east: " + east.get(1).getPlays());
        System.out.println("Both playlists refer to the same Song object: "
                + (vCar.get(2) == east.get(1)));
        System.out.println("Bolme plays in v car: " + vCar.get(3).getPlays());
        System.out.println("Bolme plays in everydays: " + everydays.get(1).getPlays());

        System.out.println("\n=== Playlist operations ===");
        System.out.println("moveUp(2) in v car: " + vCar.moveUp(2));
        System.out.println("Song now at index 1: " + vCar.get(1).getTitle());

        Song removedSong = vCar.remove(3);
        System.out.println("Removed from in the car: " + removedSong.getTitle());
        System.out.println("The shared song is still in everydays: "
                + (everydays.get(1) == bolme));

        Song mostPlayed = vCar.mostPlayed();
        System.out.println("Most played in the car: " + mostPlayed.getTitle()
                + " (" + mostPlayed.getPlays() + " plays)");

        System.out.println("\n=== v car report ===");
        vCar.printReport();

        System.out.println("\n=== east report ===");
        east.printReport();

        System.out.println("\n=== everydays report ===");
        everydays.printReport();

        System.out.println("\n=== getSongs() copy check ===");
        Song[] copiedSongs = everydays.getSongs();
        copiedSongs[0] = null;
        System.out.println("The returned array was changed.");
        System.out.println("The playlist's first song is still: " + everydays.get(0).getTitle());
    }
}
