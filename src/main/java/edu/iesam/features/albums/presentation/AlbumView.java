package edu.iesam.features.albums.presentation;

import edu.iesam.features.albums.data.AlbumDataRepository;
import edu.iesam.features.albums.data.AlbumMemLocalDataSource;
import edu.iesam.features.albums.domain.GetAlbumsUseCase;

public class AlbumView {

    public void printAlbums () {

        GetAlbumsUseCase getAlbumsUseCase = new GetAlbumsUseCase(new AlbumDataRepository(new AlbumMemLocalDataSource()));
    }
}
