package in.ashokit.repository;

import in.ashokit.entity.FoodMenu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodMenuRepository extends JpaRepository<FoodMenu,Long> {
    List<FoodMenu> findByFoodCategory_CategoryName(String categoryId);

    List<FoodMenu> findByFoodNameContaining(String foodName);
}
