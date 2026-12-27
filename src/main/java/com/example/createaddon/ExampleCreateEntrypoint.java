package com.example.createaddon;

import com.example.createaddon.block.ExampleKineticMillBlock;
import com.example.createaddon.registry.ModCreateIntegrations;
import com.example.createaddon.registry.ModCreateRecipes;
import net.yigitguven.create_shared.api.CreateSharedMod;

public class ExampleCreateEntrypoint implements CreateSharedMod {
    public static final String MOD_ID = ExampleRevelEntrypoint.MOD_ID;

    @Override
    public void onInitialize() {
        ExampleKineticMillBlock.register();
        ModCreateRecipes.register();
        ModCreateIntegrations.register();
    }
}
