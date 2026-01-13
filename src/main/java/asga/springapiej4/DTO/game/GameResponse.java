package asga.springapiej4.DTO.game;

public record GameResponse (
    Long id,
    String title,
    GenreInGameResponse genre
){

        public record GenreInGameResponse (
            Long id,
            String name
        ){}

}
