package in.ashokit.service;

import in.ashokit.dto.FoodCategoryResponseDTO;
import in.ashokit.entity.FoodCategory;
import in.ashokit.exception.FoodCategoryAlreadyAvailable;
import in.ashokit.exception.FoodCategoryNotAvailable;
import in.ashokit.repository.FoodCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodCategoryService {

    @Autowired
    private FoodCategoryRepository foodCategoryRepository;

    public FoodCategoryResponseDTO createCategory(FoodCategory foodCategory)
    {
        boolean isCategoryAvailable = foodCategoryRepository.existsByCategoryName(foodCategory.getCategoryName());
        if(isCategoryAvailable)
        {
            throw new FoodCategoryAlreadyAvailable("Food category already available");
        }
        FoodCategory saved = foodCategoryRepository.save(foodCategory);
        return new FoodCategoryResponseDTO(
                saved.getCategoryId(),
                saved.getCategoryName(),
                saved.getDescription()
        );
    }


    public FoodCategoryResponseDTO updateCategory(Long id, FoodCategory foodCategory)
    {
        Optional<FoodCategory> byId = foodCategoryRepository.findById(id);
        if (byId.isPresent()) {
            FoodCategory existingCategory = byId.get();
            existingCategory.setCategoryName(foodCategory.getCategoryName());
            existingCategory.setDescription(foodCategory.getDescription());
            FoodCategory updated = foodCategoryRepository.save(existingCategory);
            return new FoodCategoryResponseDTO(
                     updated.getCategoryId(),
                    updated.getCategoryName(),
                    updated.getDescription()
             );
        } else {
            throw new FoodCategoryNotAvailable(
                    "Food category not found with ID: " + id
            );
        }
    }

    public FoodCategoryResponseDTO deleteCategoryById(Long id)
    {
        Optional<FoodCategory> byId = foodCategoryRepository.findById(id);
        if(byId.isPresent())
        {
            FoodCategory foodCategory = byId.get();
            foodCategoryRepository.deleteById(id);
            return new FoodCategoryResponseDTO(
                    foodCategory.getCategoryId(),
                    foodCategory.getCategoryName(),
                    foodCategory.getDescription()
            );
        }else{
            throw new FoodCategoryNotAvailable(
                    "Food category not found with ID: " + id
            );
        }
    }

    public List<FoodCategoryResponseDTO> getAllFoodCategory()
    {
        List<FoodCategory> foodCategories = foodCategoryRepository.findAll();
        return foodCategories.stream()
                .map(category->new FoodCategoryResponseDTO(
                        category.getCategoryId(),
                        category.getCategoryName(),
                        category.getDescription()
                )).toList();
    }

}
