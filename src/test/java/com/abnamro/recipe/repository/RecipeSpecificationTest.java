package com.abnamro.recipe.repository;

import com.abnamro.recipe.dto.RecipeSearchCriteria;
import com.abnamro.recipe.domain.Recipe;
import com.abnamro.recipe.repository.spec.RecipeSpecification;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class RecipeSpecificationTest {

    @Test
    void build_ShouldReturnSpec_WithAllFilters() {
        // Test Case: Complex filter combining all 4 requirements
        RecipeSearchCriteria criteria = new RecipeSearchCriteria(
                true,                       // Case 1: Vegetarian
                4,                          // Case 2: Servings
                List.of("Pasta"),           // Case 3a: Include
                List.of("Salmon"),          // Case 3b: Exclude
                "oven"                      // Case 4: Text Search
        );

        Specification<Recipe> spec = RecipeSpecification.build(criteria);

        assertThat(spec).isNotNull();
    }

    @Test
    void build_ShouldReturnEmptySpec_WhenCriteriaAreNull() {
        RecipeSearchCriteria emptyCriteria = new RecipeSearchCriteria(null, null, null, null, null);
        Specification<Recipe> spec = RecipeSpecification.build(emptyCriteria);
        assertThat(spec).isNotNull();
    }
}
