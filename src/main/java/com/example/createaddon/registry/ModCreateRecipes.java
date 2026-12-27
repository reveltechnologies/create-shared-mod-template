package com.example.createaddon.registry;

import com.example.createaddon.ExampleRevelEntrypoint;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.resource.RecipeSpec;
import net.yigitguven.create_shared.api.CreateIds;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.recipe.CreateRecipeSpec;
import net.yigitguven.create_shared.api.recipe.CreateRecipeType;
import net.yigitguven.create_shared.api.recipe.FluidIngredient;
import net.yigitguven.create_shared.api.recipe.HeatCondition;
import net.yigitguven.create_shared.api.recipe.ProcessingOutput;
import net.yigitguven.create_shared.api.recipe.SequencedStep;

import java.util.List;

public final class ModCreateRecipes {
    private ModCreateRecipes() {
    }

    public static void register() {
        CreateRegistryService create = CreateRegistryService.INSTANCE;
        String modId = ExampleRevelEntrypoint.MOD_ID;

        // Pressing
        create.registerCreateRecipe(CreateRecipeSpec.pressing(
                ResourceId.of(modId, "pressing/brass_gear_plate"),
                RecipeSpec.Ingredient.item(CreateIds.BRASS_INGOT),
                ProcessingOutput.of(ModItems.BRASS_GEAR_PLATE)
        ));

        // Crushing with chance byproduct
        create.registerCreateRecipe(CreateRecipeSpec.crushing(
                ResourceId.of(modId, "crushing/precision_module_recycle"),
                RecipeSpec.Ingredient.item(ModItems.PRECISION_MODULE),
                200,
                ProcessingOutput.of(CreateIds.BRASS_INGOT, 1),
                ProcessingOutput.chance(CreateIds.COGWHEEL, 1, 0.5f)
        ));

        // Heated mixing with fluid input
        create.registerCreateRecipe(CreateRecipeSpec.builder(
                        ResourceId.of(modId, "mixing/heated_gear_plate"),
                        CreateRecipeType.MIXING)
                .ingredient(RecipeSpec.Ingredient.item(CreateIds.ANDESITE_ALLOY))
                .fluidIngredient(FluidIngredient.fluid(ResourceId.minecraft("lava"), 100))
                .heatCondition(HeatCondition.HEATED)
                .result(ProcessingOutput.of(ModItems.BRASS_GEAR_PLATE, 2))
                .build());

        // Sequenced Assembly
        create.registerCreateRecipe(CreateRecipeSpec.sequencedAssembly(
                ResourceId.of(modId, "sequenced_assembly/precision_module"),
                RecipeSpec.Ingredient.item(ModItems.BRASS_GEAR_PLATE),
                ModItems.INCOMPLETE_PRECISION_MODULE,
                2,
                List.of(
                        SequencedStep.deploying(RecipeSpec.Ingredient.item(CreateIds.COGWHEEL)),
                        SequencedStep.pressing(),
                        SequencedStep.filling(FluidIngredient.fluid(ResourceId.minecraft("water"), 100))
                ),
                ProcessingOutput.chance(ModItems.PRECISION_MODULE, 1, 0.9f),
                ProcessingOutput.chance(CreateIds.BRASS_INGOT, 1, 0.1f)
        ));
    }
}
