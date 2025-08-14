package dev.andersonGilvan.devFoods.Modules.Food.UseCases.ListFoodByIdUseCase;


import dev.andersonGilvan.devFoods.Modules.Food.DTO.ListFoodDTO;
import dev.andersonGilvan.devFoods.Modules.Food.Repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ListFoodByIdService {

    @Autowired
    private FoodRepository repository;

    public ListFoodDTO findById(UUID id) {

        var food = this.repository.getReferenceById(id);

        return new ListFoodDTO(food);

    }

}
