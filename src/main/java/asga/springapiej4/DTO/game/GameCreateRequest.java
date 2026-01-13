package asga.springapiej4.DTO.game;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record GameCreateRequest(
        @NotBlank(message = "El título es obligatorio")
        String title,

        @NotNull(message = "El ID del género es obligatorio")
        Long genreId
) {}
