package asga.springapiej4.services;

import asga.springapiej4.DTO.game.GameCreateRequest;
import asga.springapiej4.DTO.game.GameResponse;
import asga.springapiej4.DTO.genre.GenreCreateRequest;
import asga.springapiej4.DTO.genre.GenreResponse;
import asga.springapiej4.models.Game;
import asga.springapiej4.models.Genre;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class GameService {

    private List<Game> games = new ArrayList<>(Arrays.asList(
            new Game(1L, "Zelda", new Genre("Aventura")),
            new Game(2L, "Fifa 23", new Genre("Deportes")),
            new Game(3L, "Resident Evil", new Genre("Survival Horror"))
    ));

    public GameResponse toResponse(Game game) {
        return new GameResponse(
                game.getId(),
                game.getTitle(),
                new GameResponse.GenreInGameResponse(
                        game.getGenre().getId(),
                        game.getGenre().getName()
                )
        );
    }

    public Game toEntity(GameCreateRequest request, Genre genre) {
        Game game = new Game();
        game.setTitle(request.title());
        game.setGenre(genre);
        return game;
    }
//a


    /*
    private int indexCounter = 4;

    public List<Game> index(){
        return games;
    }

    public Game getGame(int id) {
        return games.stream()
                .filter(g -> id == g.getId())
                .findAny()
                .orElse(null);
    }

    public Game addGame(@Valid Game game) {
        game.setId(this.indexCounter++);
        games.add(game);

        return game;
    }

    public Game editGame(@Valid Game game, int id) throws Exception{
        Game gameAux = getGame(id);

        if(gameAux != null){
            int pos = games.indexOf(gameAux);
            games.remove(pos);
            game.setId(id);
            games.add(pos, game);
        }else throw new Exception("Game not found");

        return game;
    }

    public void removeGame(int id) throws Exception{
        Game gameAux = getGame(id);

        if(gameAux != null){
            int pos = games.indexOf(gameAux);
            games.remove(pos);
        }else throw new Exception();
    }*/
}
