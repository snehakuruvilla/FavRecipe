package com.abnamro.recipe.api;

import com.abnamro.recipe.exception.RecipeNotFoundException;
import com.abnamro.recipe.service.RecipeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RecipeController.class)
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RecipeService recipeService;

    @Test
    void shouldReturn404WhenRecipeNotFound() throws Exception {
        long recipeId = 99L;

        doThrow(new RecipeNotFoundException(recipeId))
                .when(recipeService).deleteRecipe(recipeId);

        mockMvc.perform(delete("/api/v1/recipes/{id}", recipeId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message")
                        .value("Recipe not found with id: " + recipeId));
    }
}

