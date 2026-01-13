package com.abnamro.recipe.service;

import com.abnamro.recipe.domain.Recipe;
import com.abnamro.recipe.dto.RecipeDTO;
import com.abnamro.recipe.dto.RecipeSearchCriteria;
import com.abnamro.recipe.exception.RecipeNotFoundException;
import com.abnamro.recipe.repository.RecipeRepository;
import com.abnamro.recipe.repository.spec.RecipeSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeRepository repository;

    @Transactional(readOnly = true)
    public List<RecipeDTO> searchRecipes(RecipeSearchCriteria criteria) {
        return repository.findAll(RecipeSpecification.build(criteria))
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public RecipeDTO createRecipe(RecipeDTO dto) {
        Recipe recipe = Recipe.builder()
                .name(dto.name())
                .vegetarian(dto.vegetarian())
                .servings(dto.servings())
                .ingredients(dto.ingredients())
                .instructions(dto.instructions())
                .build();

        return convertToDTO(repository.save(recipe));
    }

    @Transactional
    public void deleteRecipe(Long id) {
        if (!repository.existsById(id)) {
            throw new RecipeNotFoundException(id);
        }
        repository.deleteById(id);
    }

    private RecipeDTO convertToDTO(Recipe recipe) {
        return new RecipeDTO(
                recipe.getId(),
                recipe.getName(),
                recipe.getVegetarian(),
                recipe.getServings(),
                recipe.getIngredients(),
                recipe.getInstructions()
        );
    }
}