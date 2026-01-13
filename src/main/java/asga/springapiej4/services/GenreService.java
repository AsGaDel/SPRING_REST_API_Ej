package asga.springapiej4.services;


import asga.springapiej4.DTO.genre.GenreCreateRequest;
import asga.springapiej4.DTO.genre.GenreResponse;
import asga.springapiej4.models.Genre;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {

    public GenreResponse toResponse(Genre genre) {
        List<GenreResponse.GamesInGenreResponse> gamesResponse =
                genre.getGames().stream()
                        .map(game -> new GenreResponse.GamesInGenreResponse(
                                game.getId(),
                                game.getTitle()
                        ))
                        .toList();

        return new GenreResponse(
                genre.getId(),
                genre.getName(),
                gamesResponse
        );
    }

    public Genre toEntity(GenreCreateRequest request) {
        Genre genre = new Genre();
        genre.setName(request.name());
        return genre;
    }

}
