package com.abnamro.recipe.service;

import com.abnamro.recipe.domain.Recipe;
import com.abnamro.recipe.dto.RecipeDTO;
import com.abnamro.recipe.exception.RecipeNotFoundException;
import com.abnamro.recipe.repository.RecipeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecipeServiceTest {

    @Mock
    private RecipeRepository repository;

    @InjectMocks
    private RecipeService service;

    @Test
    void createRecipe_ShouldSaveAndReturnDto() {
        // Arrange
        RecipeDTO inputDto = new RecipeDTO(null, "Pasta", true, 2, Set.of("Tomato"), "Cook it");
        Recipe savedEntity = new Recipe();
        savedEntity.setId(1L);
        savedEntity.setName("Pasta");

        when(repository.save(any(Recipe.class))).thenReturn(savedEntity);

        // Act
        RecipeDTO result = service.createRecipe(inputDto);

        // Assert
        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("Pasta");
        verify(repository, times(1)).save(any(Recipe.class));
    }

    @Test
    void deleteRecipe_ShouldThrowException_WhenIdDoesNotExist() {
        // Arrange
        Long invalidId = 99L;
        when(repository.existsById(invalidId)).thenReturn(false);

        // Act & Assert
        assertThrows(RecipeNotFoundException.class, () -> service.deleteRecipe(invalidId));
        verify(repository, never()).deleteById(any());
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistingRecipe() {
        when(repository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> service.deleteRecipe(99L))
                .isInstanceOf(RecipeNotFoundException.class)
                .hasMessageContaining("Recipe not found");
    }

}
