package edu.iesam.features.albums.data;

import edu.iesam.features.albums.domain.Album;

import java.util.ArrayList;

public class AlbumMemLocalDataSource {

    public ArrayList <Album> albumsMemStorage = new ArrayList<>();

    public AlbumMemLocalDataSource () { initData (); }

    private void initData () {
        Album a1 = new Album("Album1", "2025", "Genero1");
        Album a2 = new Album("Album2", "2026", "Genero2");
    }

    public ArrayList <Album> findAll (){
        return albumsMemStorage;
    }

}
