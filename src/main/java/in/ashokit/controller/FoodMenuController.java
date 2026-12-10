package in.ashokit.controller;

import in.ashokit.dto.FoodCategoryResponseDTO;
import in.ashokit.dto.FoodMenuResponseDTO;
import in.ashokit.entity.FoodMenu;
import in.ashokit.repository.FoodMenuRepository;
import in.ashokit.service.FoodMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.net.ssl.HttpsURLConnection;
import java.util.List;

@RestController
@RequestMapping("/api/foodMenu")
public class FoodMenuController {

    @Autowired
    private FoodMenuService foodMenuService;

    @PostMapping("/saveFoodMenu")
    public ResponseEntity<FoodMenuResponseDTO> saveFoodMenu(@RequestBody FoodMenu foodMenu)
    {
        FoodMenuResponseDTO foodMenuResponseDTO = foodMenuService.crateFoodMenu(foodMenu);
        return new ResponseEntity<>(foodMenuResponseDTO, HttpStatus.CREATED);
    }

    @PutMapping("/updateFoodMenu/{id}")
    public ResponseEntity<FoodMenuResponseDTO> updateFoodMenu(@PathVariable Long id, @RequestBody FoodMenu foodMenu)
    {
        FoodMenuResponseDTO foodMenuResponseDTO = foodMenuService.updateFoodMenu(id, foodMenu);
        return new ResponseEntity<>(foodMenuResponseDTO,HttpStatus.OK);
    }

    @DeleteMapping("/deleteFoodMenuById/{id}")
    public ResponseEntity<FoodMenuResponseDTO> deleteFoodMenuById(@PathVariable Long id)
    {
        FoodMenuResponseDTO foodMenuResponseDTO = foodMenuService.deleteFoodMenuById(id);
        return new ResponseEntity<>(foodMenuResponseDTO, HttpStatus.OK);
    }

    @GetMapping("/displayAllFoodMenu")
    public ResponseEntity<List<FoodMenuResponseDTO>> displayAllFoodMenu()
    {
        List<FoodMenuResponseDTO> foodMenuResponseDTOS = foodMenuService.displayAllFoodMenu();
        return new ResponseEntity<>(foodMenuResponseDTOS, HttpStatus.OK);
    }

    @GetMapping("/displayFoodMenuByCategoryId/{id}")
    public ResponseEntity<List<FoodMenuResponseDTO>> displayFoodMenuByFoodCategoryId(@PathVariable Long id)
    {
        List<FoodMenuResponseDTO> foodMenuResponseDTOS = foodMenuService.displayFoodMenuByFoodCategoryId(id);
        return new ResponseEntity<>(foodMenuResponseDTOS,HttpStatus.OK);
    }

    @GetMapping("/displayFoodMenuByFooCategorydName/{foodCategoryName}")
    public ResponseEntity<List<FoodMenuResponseDTO>> displayFoodMenuByFoodCategoryName(@PathVariable String foodCategoryName)
    {
        List<FoodMenuResponseDTO> foodMenuResponseDTOS = foodMenuService.displayFoodMenuByFoodCategoryName(foodCategoryName);
        return new ResponseEntity<>(foodMenuResponseDTOS,HttpStatus.OK);
    }

    @GetMapping("/displayFoodMenuByFoodName/{foodName}")
    public ResponseEntity<List<FoodMenuResponseDTO>> displayFoodMenuByFoodName(@PathVariable String foodName)
    {
        List<FoodMenuResponseDTO> foodMenuResponseDTOS = foodMenuService.displayFoodMenuByFoodName(foodName);
        return new ResponseEntity<>(foodMenuResponseDTOS,HttpStatus.OK);
    }
}
