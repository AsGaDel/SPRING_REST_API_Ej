package asga.springapiej4.models;


// Crear dos modelos, Game y Genre, que tengan entre ellos una relación one-to-many.
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "genres")
public class Genre {

    @Id
    private Long id;

    @NotNull(message = "Este campo es obligatorio")
    @NotBlank(message = "Este campo no puede estar vacío")
    @Size(min=3, max=20, message = "El nombre del género ha de tener entre 3 y 20 caracteres")
    private String name;

    @OneToMany(mappedBy = "genre", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Game> games = new ArrayList<>();

    public Genre(String name) {
        this.name = name;
    }

}
