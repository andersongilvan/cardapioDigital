package dev.andersonGilvan.devFoods.Modules.Food.UseCases.UpdateFoodUseCase;


import dev.andersonGilvan.devFoods.Modules.Food.DTO.UpdateFoodDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/food")
public class UpdateFoodController {

    @Autowired
    private UpdateFoodService service;

    @PutMapping
    public ResponseEntity updateFood(@RequestBody @Valid UpdateFoodDTO dto) {

        this.service.update(dto);

        return ResponseEntity.noContent().build();
    }

}
