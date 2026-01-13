package com.abnamro.recipe.api;

import com.abnamro.recipe.dto.RecipeDTO;
import com.abnamro.recipe.dto.RecipeSearchCriteria;
import com.abnamro.recipe.service.RecipeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/recipes")
@RequiredArgsConstructor
@Tag(name = "Recipe Management", description = "Endpoints for managing and filtering recipes")
public class RecipeController {
    private final RecipeService recipeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add a new recipe")
    public RecipeDTO create(@Valid @RequestBody RecipeDTO dto) {
        return recipeService.createRecipe(dto);
    }

    @GetMapping
    @Operation(summary = "Fetch and filter recipes based on multiple criteria")
    public List<RecipeDTO> search(RecipeSearchCriteria criteria) {
        return recipeService.searchRecipes(criteria);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove a recipe by ID")
    public void delete(@PathVariable Long id) {
        recipeService.deleteRecipe(id);
    }
}
