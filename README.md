# Grocery Manager

## Description

This is a meal planner that walks you through defining all the groceries and creating recipes and assigning the ingredients to them all organized where you can assign them to as many meals as you would like. At the end, it would show an organized meal plan by day and meal in a nice user friendly table.

## Classes (44 classes, 4 images)

### Base (4 classes)

**Main.java** The driver class

**AGENTS.md** Shows AI usage for building this program

**plan.md** Shows the plan I had for building this program

**README.md** This file which shows how to run the program and the description

### Utilities (1 class)

**AppFonts.java** Loads my handwriting font

### Images (4 images)

**add.png** My "Add Button" drawing

**edit.png** My "Edit Button" drawing

**remove.png** My "Remove Button" drawing

**hand.png** My hand drawing

### Model (11 classes)

**Groceries.java** The Groceries model

**GroceriesTableModel.java** The table model for the groceries

**Ingredients.java** The Ingredients model

**IngredientsTableModel.java** The table model for the ingredients

**MealPlan.java** The Meal Plan model

**MealPlanTableModel.java** The table model for the meal plan

**Meals.java** The Meals model

**MealsListModel.java** The list model for the meals

**Recipe.java** The Recipe model

**RecipeListModel.java** The list model for the recipe

**Unit.java** The Unit enum

### View (23 classes)

**Frame.java** Sets the title of the window and adds the Header and Stepper panels

**Header.java** Shows the title and subtitle

**Stepper.java** The tabs to divide the content

**SplitPane.java** Shows the recipe tab master-detail recipe content

**RecipePanel.java** Shows the recipe list

**IngredientsPanel.java** Shows the ingredients table

**RecipeManagement.java** Shows the buttons to manage the recipes

**IngredientsPlaceholder.java** Shows the ingredients placeholder JLabel

**GroceriesPanel.java** Shows the groceries table

**GroceriesManagement.java** Shows the buttons to manage the groceries

**NewIngredientDialog.java** A custom dialog for adding an ingredient

**NewGroceryDialog.java** A custom dialog for adding a grocery

**Photo.java** Loads a photo

**AssignRecipesSplitPane.java** Shows a split view of the recipe and meal selection panel

**MealsSelectionPanel.java** The meal selection part of assigning a recipe to a meal and day

**RecipeSelectionPanel.java** The recipe selection part of assigning a recipe to a meal and day

**AssignRecipesToDaysSplitPane.java** Shows a vertical split view of the split view of recipe and meal selection panel and the days selection

**DaysSelectionPanel.java** The days of the week selection part of assigning a recipe to a meal and day

**MealPlanPanel.java** The table for the meal plan

**WrappedTextRenderer.java** Makes the MealPlan table expand vertically when the cell space runs out (fully AI generated due to time constraints)

**IconButton.java** Turns a JButton into an icon button

**IngredientsManagement.java** Buttons to manage the ingredients

**MealManagement.java** Buttons to manage the meals

### Controller (5 classes)

**AssignRecipesController.java** The controller for interacting with assigning the recipes

**GroceriesController.java** The controller for interacting with the groceries

**IngredientsController.java** The controller for interacting with the ingredients

**MealController.java** The controller for interacting with the meals

**RecipeController.java** The controller for interacting with the recipes

## Usage

In order to start the Grocery Manager GUI program, you need to compile it and then run it with the following commands:

1. `find src -name "*.java" -print0 | xargs -0 javac -d out && cp -R src/img out/`
2. `java -cp "out" Main`
