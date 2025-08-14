package dev.andersonGilvan.devFoods.Modules.Food.DTO;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record UpdateFoodDTO(
        @NotNull(message = "Required field")
        UUID id,
        @NotNull(message = "Required field")
        String name,
        @NotNull(message = "Required field")
        String description,
        @NotNull(message = "Required field")
        String imgUrl,
        @NotNull(message = "required filed")
        double price
) {
}
