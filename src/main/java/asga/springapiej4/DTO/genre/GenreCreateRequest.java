package asga.springapiej4.DTO.genre;

import jakarta.validation.constraints.NotBlank;

public record GenreCreateRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String name,

        String description
) {}

