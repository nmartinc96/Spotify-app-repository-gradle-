package edu.iesam.features.songs.presentation;

import edu.iesam.features.songs.domain.GetSongsUseCase;
import edu.iesam.features.songs.domain.Song;

import java.util.ArrayList;

public class SongView {

    public static void printSong(){

        GetSongsUseCase  getSongsUseCase = new GetSongsUseCase();

        ArrayList <Song>  songArrayList = getSongsUseCase.execute();

        System.out.println(songArrayList);

    }
}

