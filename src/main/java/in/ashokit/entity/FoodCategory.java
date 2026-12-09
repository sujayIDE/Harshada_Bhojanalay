package in.ashokit.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "food_category")
@Data
public class FoodCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long categoryId;

    private String categoryName;
    private String description;

    @OneToMany(mappedBy = "foodCategory")
    private List<FoodMenu> foodMenuList;
}
