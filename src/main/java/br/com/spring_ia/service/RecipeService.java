package br.com.spring_ia.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RecipeService {

    private final ChatModel chatModel;

    public RecipeService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String createRecipe(String ingredients, String cuisine, String dietaryRestrictions) {
        var template = """
                Create a recipe using the following ingredients: {ingredients}.
                The preferred cuisine is {cuisine}.
                The dietary restrictions are: {dietaryRestrictions}.
                Provide the recipe in the following format:
                - Title of the recipe
                - List of ingredients with amounts
                - Step-by-step cooking instructions
                - Optional: A brief description or serving suggestions
                """;

        PromptTemplate promptTemplate = new PromptTemplate(template);
        Map<String, Object> params = Map.of(
                "ingredients", ingredients,
                "cuisine", cuisine,
                "dietaryRestrictions", dietaryRestrictions
        );

        Prompt prompt = promptTemplate.create(params);

        try {
            return chatModel.call(prompt).getResult().getOutput().getText();
        } catch (Exception e) {
            return "An error occurred while generating the recipe. Please try again later.";
        }
    }
}
