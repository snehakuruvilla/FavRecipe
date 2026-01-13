package com.abnamro.recipe.repository.spec;

import com.abnamro.recipe.domain.Recipe;
import com.abnamro.recipe.dto.RecipeSearchCriteria;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class RecipeSpecification {

    public static Specification<Recipe> build(RecipeSearchCriteria criteria) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // 1. Filter: Vegetarian
            if (criteria.vegetarian() != null) {
                predicates.add(cb.equal(root.get("vegetarian"), criteria.vegetarian()));
            }

            // 2. Filter: Servings
            if (criteria.servings() != null) {
                predicates.add(cb.equal(root.get("servings"), criteria.servings()));
            }

            // 3. Filter: Include Ingredients (Recipe must contain these)
            if (!CollectionUtils.isEmpty(criteria.includeIngredients())) {
                for (String ingredient : criteria.includeIngredients()) {
                    predicates.add(cb.isMember(ingredient, root.get("ingredients")));
                }
            }

            // 4. Filter: Exclude Ingredients (Recipe must NOT contain these)
            if (!CollectionUtils.isEmpty(criteria.excludeIngredients())) {
                for (String excluded : criteria.excludeIngredients()) {
                    predicates.add(cb.isNotMember(excluded, root.get("ingredients")));
                }
            }

            // 5. Filter: Text search in instructions (Case-Insensitive)
            if (StringUtils.hasText(criteria.textSearch())) {
                String searchPattern = "%" + criteria.textSearch().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("instructions")), searchPattern));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
