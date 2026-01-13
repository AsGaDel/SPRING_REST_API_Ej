package asga.springapiej4.controllers;

import asga.springapiej4.models.Genre;
import asga.springapiej4.models.Game;
import asga.springapiej4.services.GameService;
import asga.springapiej4.services.GenreService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/games")
public class GameController {

    @Autowired
    GameService gs;

    @GetMapping("/")
    public ResponseEntity getGames(){
        return ResponseEntity.ok(gs.index());
    }

    @GetMapping("/{id}")
    public ResponseEntity getGame(@PathVariable int id){
        return ResponseEntity.ok(gs.getGame(id));
    }

    @PostMapping("/")
    public ResponseEntity<?> create(@Valid @RequestBody Game game){
        return ResponseEntity.status(HttpStatus.CREATED).body(gs.addGame(game));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@Valid @RequestBody Game game, @PathVariable int id) {
        try{
            return ResponseEntity.ok(gs.editGame(game, id));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recurso no encontrado");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id){
        try{
            gs.removeGame(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recurso no encontrado");
        }
    }
}
