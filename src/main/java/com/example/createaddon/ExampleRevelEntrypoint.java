package com.example.createaddon;

import com.example.createaddon.registry.ModItems;
import com.reveltechnologies.revel_lib.api.RevelLibMod;

public class ExampleRevelEntrypoint implements RevelLibMod {
    public static final String MOD_ID = "example_create_addon";

    @Override
    public void onInitialize() {
        ModItems.register();
    }
}
