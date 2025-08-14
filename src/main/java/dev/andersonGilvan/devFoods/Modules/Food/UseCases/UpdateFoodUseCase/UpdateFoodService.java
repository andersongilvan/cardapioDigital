package dev.andersonGilvan.devFoods.Modules.Food.UseCases.UpdateFoodUseCase;


import dev.andersonGilvan.devFoods.Modules.Food.DTO.ListFoodDTO;
import dev.andersonGilvan.devFoods.Modules.Food.DTO.UpdateFoodDTO;
import dev.andersonGilvan.devFoods.Modules.Food.Repository.FoodRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UpdateFoodService {

    @Autowired
    private FoodRepository repository;

    @Transactional
    public void update(UpdateFoodDTO dto) {
        var food = this.repository.getReferenceById(dto.id());

        food.update(dto);

    }

}
