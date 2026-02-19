package edu.iesam.features.authors.domain;

import java.util.ArrayList;

public class SaveAuthorUseCase {

    private AuthorRepository authorRepository;

    public SaveAuthorUseCase (AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
    }

    public ArrayList <Author> execute (){
        return authorRepository.save(Author);
    }
}
