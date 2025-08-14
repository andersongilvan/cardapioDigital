package dev.andersonGilvan.devFoods.Modules.Food.UseCases.ListFoodByIdUseCase;

import dev.andersonGilvan.devFoods.Modules.Food.DTO.ListFoodDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/food")
public class ListFoodByIdController {

    @Autowired
    private ListFoodByIdService service;

    @GetMapping("/{id}")
    public ResponseEntity<ListFoodDTO> findFoodById(@PathVariable UUID id) {

        var result = this.service.findById(id);

        return ResponseEntity.ok(result);

    }

}
