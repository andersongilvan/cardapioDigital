package dev.andersonGilvan.devFoods.Modules.Food.UseCases.CreateFoodUseCase;


import dev.andersonGilvan.devFoods.Modules.Food.DTO.CreateFoodDTO;
import dev.andersonGilvan.devFoods.Modules.Food.DTO.ListFoodDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/food")
public class CreateFoodController {

    @Autowired
    private CreateFoodService service;

    @PostMapping
    public ResponseEntity<ListFoodDTO> createFood(@RequestBody @Valid CreateFoodDTO dto,
                                                  UriComponentsBuilder uriBuilder) {

        var result = this.service.create(dto);

        var uri = uriBuilder.path("/food/{id}").buildAndExpand(result.id()).toUri();


        return ResponseEntity.created(uri).body(result);

    }

}
