package dev.andersonGilvan.devFoods.Modules.Food.DTO;

import dev.andersonGilvan.devFoods.Modules.Food.Entity.FoodEntity;
import dev.andersonGilvan.devFoods.Modules.Food.Enum.Category;

import java.util.UUID;

public record ListFoodDTO(UUID id, String name, String description,
                          String imgUrl, Category category, double price) {


    public ListFoodDTO(FoodEntity food) {
        this(food.getId(), food.getName(), food.getDescription(),
                food.getImgUrl(), food.getCategory(), food.getPrice());
    }
}
