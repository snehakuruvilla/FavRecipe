package com.abnamro.recipe.api;

import com.abnamro.recipe.dto.RecipeDTO;
import com.abnamro.recipe.service.RecipeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RecipeController.class)
class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private RecipeService recipeService;

    @Test
    @DisplayName("POST /api/v1/recipes - Success Case")
    void createRecipe_ShouldReturn201() throws Exception {
        RecipeDTO recipeDTO = new RecipeDTO(1L, "Salad", true, 2, Set.of("Lettuce"), "Mix it");

        when(recipeService.createRecipe(any(RecipeDTO.class))).thenReturn(recipeDTO);

        mockMvc.perform(post("/api/v1/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(recipeDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Salad"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("POST /api/v1/recipes - Validation Failure (Servings < 1)")
    void createRecipe_ShouldReturn400_WhenInvalid() throws Exception {
        // Servings is 0, which violates @Min(1)
        RecipeDTO invalidRecipe = new RecipeDTO(null, "Bad Recipe", true, 0, Set.of("Water"), "Drink it");

        mockMvc.perform(post("/api/v1/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRecipe)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation Failed"))
                .andExpect(jsonPath("$.errors.servings").exists());
    }

    @Test
    @DisplayName("GET /api/v1/recipes - Search Returns List")
    void getAllRecipes_ShouldReturnList() throws Exception {
        when(recipeService.searchRecipes(any())).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/recipes")
                        .param("vegetarian", "true")
                        .param("servings", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
}
