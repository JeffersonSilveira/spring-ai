package br.com.spring_ia.controller;

import br.com.spring_ia.service.ChatService;
import br.com.spring_ia.service.RecipeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GenerativeAIController {

    private final ChatService chatService;
    private final RecipeService recipeService;

    public GenerativeAIController(ChatService chatService, RecipeService recipeService) {
        this.chatService = chatService;
        this.recipeService = recipeService;
    }

    @GetMapping("ask-ai")
    public String getResponse(@RequestParam String prompt) {
        return chatService.getResponse(prompt);
    }

    @GetMapping("ask-ai-options")
    public String getResponseWithOptions(@RequestParam String prompt) {
        return chatService.getResponseWithOptions(prompt);
    }

    @GetMapping("recipe-creator")
    public String recipeCreator(@RequestParam(required = false) String ingredients,
                                @RequestParam(required = false) String cuisine,
                                @RequestParam(required = false) String dietaryRestrictions) {

        if (ingredients == null || ingredients.isEmpty()) {
            return "Please provide ingredients for the recipe.";
        }
        if (cuisine == null || cuisine.isEmpty()) {
            return "Please provide a cuisine type for the recipe.";
        }
        if (dietaryRestrictions == null || dietaryRestrictions.isEmpty()) {
            return "Please specify any dietary restrictions.";
        }

        return recipeService.createRecipe(ingredients, cuisine, dietaryRestrictions);
    }
}
