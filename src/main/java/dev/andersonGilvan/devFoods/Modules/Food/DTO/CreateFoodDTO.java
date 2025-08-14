package dev.andersonGilvan.devFoods.Modules.Food.DTO;

import dev.andersonGilvan.devFoods.Modules.Food.Enum.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateFoodDTO(
        @NotBlank(message = "required field")
        String name,
        @NotBlank(message = "required field")
        String description,
        @NotBlank(message = "required field")
        String imgUrl,
        @NotNull(message = "required field")
        Category category,
        @NotNull(message = "Required field")
        double price
) {
}
