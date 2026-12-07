package in.ashokit.controller;

import in.ashokit.dto.FoodCategoryResponseDTO;
import in.ashokit.entity.FoodCategory;
import in.ashokit.service.FoodCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foodCategory")
public class FoodCategoryController {

    @Autowired
    private FoodCategoryService foodCategoryService;

    @PostMapping("/saveFoodCategory")
    public ResponseEntity<FoodCategoryResponseDTO> saveFoodCategory(@RequestBody FoodCategory foodCategory)
    {
        FoodCategoryResponseDTO category = foodCategoryService.createCategory(foodCategory);
        return new ResponseEntity<>(category, HttpStatus.CREATED);

    }

    @PutMapping("/updateFoodCategory/{id}")
    public ResponseEntity<FoodCategoryResponseDTO> updateFoodCategory(@PathVariable Long id, @RequestBody FoodCategory foodCategory)
    {
        FoodCategoryResponseDTO updatedCategory = foodCategoryService.updateCategory(id, foodCategory);
        return new ResponseEntity<>(updatedCategory,HttpStatus.OK);
    }

    @DeleteMapping("/deleteFoodCategory/{id}")
    public ResponseEntity<FoodCategoryResponseDTO> deleteFoodCategory(@PathVariable Long id)
    {
        FoodCategoryResponseDTO foodCategory = foodCategoryService.deleteCategoryById(id);
        return new ResponseEntity<>(foodCategory,HttpStatus.OK);
    }

    @GetMapping("/displayAllFoodCategory")
    public ResponseEntity<List<FoodCategoryResponseDTO>> displayAllFoodCategory()
    {
        List<FoodCategoryResponseDTO> allFoodCategory = foodCategoryService.getAllFoodCategory();
        return new ResponseEntity<>(allFoodCategory,HttpStatus.OK);
    }
}
