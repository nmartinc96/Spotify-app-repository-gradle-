package edu.iesam.features.albums.data;

import edu.iesam.features.albums.domain.Album;

import java.util.ArrayList;

public class AlbumApiLocalDataSource {

    public ArrayList <Album> albumsApiStorage = new ArrayList<>();

    public AlbumApiLocalDataSource () { initData ();}

    private void initData () {

        Album album1 = new Album("Api Album 1", "Api 2025", "Api Género 1" );
        albumsApiStorage.add(album1);

        Album album2 = new Album("Api Album 2", "Api 2026", "Api Género 2");
        albumsApiStorage.add(album2);
    }


    public ArrayList <Album> findAll (){
        return albumsApiStorage;
    }
}
