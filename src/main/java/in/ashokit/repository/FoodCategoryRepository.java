package in.ashokit.repository;

import in.ashokit.entity.FoodCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodCategoryRepository extends JpaRepository<FoodCategory,Long> {
    boolean existsByCategoryName(String categoryName);
}
