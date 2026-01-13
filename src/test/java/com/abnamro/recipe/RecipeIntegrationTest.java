package com.abnamro.recipe;

import com.abnamro.recipe.dto.RecipeDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.util.Set;
import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RecipeIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void fullRecipeLifecycle_shouldBehaveCorrectly() {

        // 1️⃣ Create recipe
        RecipeDTO createRequest = new RecipeDTO(
                null,
                "Integration Test Recipe",
                true,
                2,
                Set.of("Salt", "Pepper"),
                "Integration test instructions"
        );

        ResponseEntity<RecipeDTO> createResponse =
                restTemplate.postForEntity(
                        "/api/v1/recipes",
                        createRequest,
                        RecipeDTO.class
                );

        assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long recipeId = createResponse.getBody().id();
        assertThat(recipeId).isNotNull();

        // 2️⃣ Verify recipe appears in list (persistence check)
        ResponseEntity<RecipeDTO[]> listResponse =
                restTemplate.getForEntity(
                        "/api/v1/recipes",
                        RecipeDTO[].class
                );

        assertThat(listResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(Arrays.stream(listResponse.getBody())
                .anyMatch(r -> r.id().equals(recipeId)))
                .isTrue();

        // 3️⃣ Delete recipe
        ResponseEntity<Void> deleteResponse =
                restTemplate.exchange(
                        "/api/v1/recipes/{id}",
                        HttpMethod.DELETE,
                        null,
                        Void.class,
                        recipeId
                );

        assertThat(deleteResponse.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);

        // 4️⃣ Verify delete via second delete (negative path)
        ResponseEntity<String> deleteAgainResponse =
                restTemplate.exchange(
                        "/api/v1/recipes/{id}",
                        HttpMethod.DELETE,
                        null,
                        String.class,
                        recipeId
                );

        assertThat(deleteAgainResponse.getStatusCode())
                .isEqualTo(HttpStatus.NOT_FOUND);
    }
}
