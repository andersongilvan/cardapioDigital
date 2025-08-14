package dev.andersonGilvan.devFoods.Modules.Food.Entity;

import dev.andersonGilvan.devFoods.Modules.Food.DTO.CreateFoodDTO;
import dev.andersonGilvan.devFoods.Modules.Food.DTO.UpdateFoodDTO;
import dev.andersonGilvan.devFoods.Modules.Food.Enum.Category;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;


@Entity
@Table(name = "tb_foods")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class FoodEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name")
    private String name;

    @Column(name = "img_url")
    private String imgUrl;

    @Column(name = "description")
    private String description;

    @Column(name = "category")
    @Enumerated(EnumType.STRING)
    private Category category;

    @Column(name = "price")
    private double price;

    public FoodEntity(CreateFoodDTO dto) {

        this.name = dto.name();
        this.description = dto.description();
        this.imgUrl = dto.imgUrl();
        this.category = dto.category();
        this.price = dto.price();

    }

    public void update(UpdateFoodDTO dto) {

        this.name = dto.name();
        this.imgUrl = dto.imgUrl();
        this.description = dto.description();
        this.price = dto.price();

    }
}
