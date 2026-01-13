package asga.springapiej4.DTO.genre;

import java.util.List;

public record GenreResponse(
        Long id,
        String name,
        List<GamesInGenreResponse> games
) {

    public record GamesInGenreResponse(
            Long id,
            String title
    ) {}
}
