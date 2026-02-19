package edu.iesam.features.authors.domain;

import java.util.ArrayList;

public interface AuthorRepository {

    public ArrayList <Author> getAuthors ();

    void save(Author author);

}
