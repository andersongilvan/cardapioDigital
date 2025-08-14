package dev.andersonGilvan.devFoods.Modules.Food.UseCases.CreateFoodUseCase;


import dev.andersonGilvan.devFoods.Modules.Food.DTO.CreateFoodDTO;
import dev.andersonGilvan.devFoods.Modules.Food.DTO.ListFoodDTO;
import dev.andersonGilvan.devFoods.Modules.Food.Entity.FoodEntity;
import dev.andersonGilvan.devFoods.Modules.Food.Repository.FoodRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateFoodService {

    @Autowired
    private FoodRepository repository;


    @Transactional
    public ListFoodDTO create(CreateFoodDTO dto) {

        var food = new FoodEntity(dto);

        this.repository.save(food);

        return new ListFoodDTO(food);
    }

}
