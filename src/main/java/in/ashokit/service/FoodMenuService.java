package in.ashokit.service;

import in.ashokit.dto.FoodMenuResponseDTO;
import in.ashokit.entity.FoodCategory;
import in.ashokit.entity.FoodMenu;
import in.ashokit.exception.FoodCategoryNotAvailable;
import in.ashokit.exception.FoodMenuAlreadyAvailable;
import in.ashokit.exception.FoodMenuNotAvailable;
import in.ashokit.repository.FoodCategoryRepository;
import in.ashokit.repository.FoodMenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodMenuService {

    @Autowired
    private FoodMenuRepository foodMenuRepository;

    @Autowired
    private FoodCategoryRepository foodCategoryRepository;

    public FoodMenuResponseDTO crateFoodMenu(FoodMenu foodMenu) {
        long categoryId = foodMenu.getFoodCategory().getCategoryId();
        FoodCategory foodCategory = foodCategoryRepository.findById(categoryId)
                .orElseThrow(() -> new FoodMenuNotAvailable("Category not found with id : " + categoryId));
        foodMenu.setFoodCategory(foodCategory);

        FoodMenu saved = foodMenuRepository.save(foodMenu);
        return new FoodMenuResponseDTO(
                saved.getFoodId(),
                saved.getFoodName(),
                saved.getFoodDescription(),
                saved.getAvailable()
        );
    }

    public FoodMenuResponseDTO updateFoodMenu(Long id, FoodMenu foodMenu) {
        Optional<FoodMenu> byId = foodMenuRepository.findById(id);
        if (byId.isPresent()) {
            FoodMenu existingFoodMenu = byId.get();
            existingFoodMenu.setFoodName(foodMenu.getFoodName());
            existingFoodMenu.setFoodDescription(foodMenu.getFoodDescription());
            existingFoodMenu.setAvailable(foodMenu.getAvailable());
            FoodMenu updated = foodMenuRepository.save(existingFoodMenu);
            return new FoodMenuResponseDTO(
                    updated.getFoodId(),
                    updated.getFoodName(),
                    updated.getFoodDescription(),
                    updated.getAvailable()
            );
        } else {
            throw new FoodMenuNotAvailable("Food Menu with this id is not available : " + id);
        }
    }


    public FoodMenuResponseDTO deleteFoodMenuById(Long id) {
        Optional<FoodMenu> byId = foodMenuRepository.findById(id);
        if (byId.isPresent()) {
            FoodMenu foodMenu = byId.get();
            foodMenuRepository.deleteById(id);
            return new FoodMenuResponseDTO(
                    foodMenu.getFoodId(),
                    foodMenu.getFoodName(),
                    foodMenu.getFoodDescription(),
                    foodMenu.getAvailable()
            );
        } else {
            throw new FoodMenuNotAvailable("Food menu is not available with this id :" + id);
        }
    }

    public List<FoodMenuResponseDTO> displayAllFoodMenu() {
        List<FoodMenu> all = foodMenuRepository.findAll();
        return all.stream()
                .map(category -> new FoodMenuResponseDTO(
                        category.getFoodId(),
                        category.getFoodName(),
                        category.getFoodDescription(),
                        category.getAvailable()
                )).toList();
    }

    public List<FoodMenuResponseDTO> displayFoodMenuByFoodCategoryId(Long foodCategoryId) {
        FoodCategory foodCategory = foodCategoryRepository.findById(foodCategoryId).orElseThrow(() -> new FoodCategoryNotAvailable("Category is not available"));
        List<FoodMenu> foodMenuList = foodCategory.getFoodMenuList();
        return foodMenuList.stream()
                .map(category -> new FoodMenuResponseDTO(
                        category.getFoodId(),
                        category.getFoodName(),
                        category.getFoodDescription(),
                        category.getAvailable()
                )).toList();
    }

    public List<FoodMenuResponseDTO> displayFoodMenuByFoodCategoryName(String foodCategoryName) {
        List<FoodMenu> foodMenus = foodMenuRepository.findByFoodCategory_CategoryName(foodCategoryName);
        return foodMenus.stream()
                .map(category -> new FoodMenuResponseDTO(
                        category.getFoodId(),
                        category.getFoodName(),
                        category.getFoodDescription(),
                        category.getAvailable()
                )).toList();
    }

    public List<FoodMenuResponseDTO> displayFoodMenuByFoodName(String foodName)
    {
        List<FoodMenu> byFoodName = foodMenuRepository.findByFoodNameContaining(foodName);
        return byFoodName.stream()
                .map(category -> new FoodMenuResponseDTO(
                        category.getFoodId(),
                        category.getFoodName(),
                        category.getFoodDescription(),
                        category.getAvailable()
                )).toList();
    }
}
