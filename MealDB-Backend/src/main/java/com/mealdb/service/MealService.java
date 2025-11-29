package com.mealdb.service;

import tools.jackson.databind.JsonNode;

public interface MealService {
	public String searchMealsByName(String name);
	public String getCategories();
	public String getMealById(String id);
	public String getRandomMeal();
	public String fetchJson(String url);
}
