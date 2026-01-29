package com.example.libraryapp.controller;

import com.example.libraryapp.dto.CategoryDto;
import com.example.libraryapp.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /**
     * Get all categories.
     */
    @GetMapping("/all")
    public ResponseEntity<List<CategoryDto>> getAllCategories() {
        List<CategoryDto> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    /**
     * Get category by ID.
     * @param id Category ID
     * @return ResponseEntity with CategoryDto
     */
    @GetMapping("/{id}")
    public ResponseEntity<CategoryDto> getCategoryById(Long id) {
        CategoryDto category = categoryService.findCategoryById(id);
        return ResponseEntity.ok(category);
    }

    /**
     * Create a new category.
     * @param categoryDto Category data
     * @return ResponseEntity with created CategoryDto
     */
    @PostMapping("/create")
    public ResponseEntity<CategoryDto> createCategory(CategoryDto categoryDto) {
        CategoryDto createdCategory = categoryService.createCategory(categoryDto);
        return ResponseEntity.ok(createdCategory);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CategoryDto> updateCategory(@PathVariable Long id, @RequestBody CategoryDto categoryDto) {
        categoryDto.setId(id);
        CategoryDto updatedCategory = categoryService.updateCategory(categoryDto);
        return ResponseEntity.ok(updatedCategory);
        }
}
