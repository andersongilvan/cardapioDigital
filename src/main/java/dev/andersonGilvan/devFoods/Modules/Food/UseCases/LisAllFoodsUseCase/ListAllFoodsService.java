package dev.andersonGilvan.devFoods.Modules.Food.UseCases.LisAllFoodsUseCase;


import dev.andersonGilvan.devFoods.Modules.Food.DTO.ListFoodDTO;
import dev.andersonGilvan.devFoods.Modules.Food.Repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

@Service
public class ListAllFoodsService {

    @Autowired
    private FoodRepository repository;

    public Page<ListFoodDTO> getAll(@PageableDefault(size = 10, sort = "name") Pageable page) {

        var allFoods = this.repository.findAll(page);

        return allFoods.map(ListFoodDTO::new);

    }

}
