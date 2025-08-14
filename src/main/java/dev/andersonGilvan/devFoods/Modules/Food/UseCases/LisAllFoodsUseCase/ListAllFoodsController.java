package dev.andersonGilvan.devFoods.Modules.Food.UseCases.LisAllFoodsUseCase;


import dev.andersonGilvan.devFoods.Modules.Food.DTO.ListFoodDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/foods")
public class ListAllFoodsController {

    @Autowired
    private ListAllFoodsService service;

    @GetMapping
    public ResponseEntity<Page<ListFoodDTO>> listAllFoods(Pageable pageable) {

        var result = this.service.getAll(pageable);

        return ResponseEntity.ok(result);

    }

}
