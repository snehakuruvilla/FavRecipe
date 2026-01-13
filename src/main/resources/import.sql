INSERT INTO recipes (name, vegetarian, servings, instructions, created_at, updated_at, version)
VALUES ('Oven Roasted Salmon', false, 2, 'Bake salmon in the oven at 200C.', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO recipes (name, vegetarian, servings, instructions, created_at, updated_at, version)
VALUES ('Vegetarian Pasta', true, 4, 'Boil pasta and add fresh tomato sauce.', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO recipe_ingredients (recipe_id, ingredient) VALUES (1, 'salmon'), (1, 'lemon'), (1, 'dill');
INSERT INTO recipe_ingredients (recipe_id, ingredient) VALUES (2, 'pasta'), (2, 'tomato'), (2, 'garlic');