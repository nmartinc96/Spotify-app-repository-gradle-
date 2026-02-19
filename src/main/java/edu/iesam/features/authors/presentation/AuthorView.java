package edu.iesam.features.authors.presentation;

import edu.iesam.features.authors.data.AuthorDataRepository;
import edu.iesam.features.authors.data.AuthorMemLocalDataSource;
import edu.iesam.features.authors.domain.GetAuthorUseCase;

public class AuthorView {

    public void printAuthors (){

        /*
        Supuestamente esto es lo mismo
        AuthorMemLocalDataSource authorMemLocalDataSource = new AuthorMemLocalDataSource();
        AuthorDataRepository  authorDataRepository = new AuthorDataRepository(authorMemLocalDataSource);
        */

        GetAuthorUseCase getAuthorUseCase = new GetAuthorUseCase(new AuthorDataRepository(new AuthorMemLocalDataSource()));

    }

}
