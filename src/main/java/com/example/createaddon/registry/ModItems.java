package com.example.createaddon.registry;

import com.example.createaddon.ExampleRevelEntrypoint;
import com.reveltechnologies.revel_lib.api.ItemSettings;
import com.reveltechnologies.revel_lib.api.RegistryService;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.item.CreativeTabSettings;

public final class ModItems {
    public static final ResourceId MAIN_TAB = ResourceId.of(ExampleRevelEntrypoint.MOD_ID, "main");
    public static final ResourceId BRASS_GEAR_PLATE = ResourceId.of(ExampleRevelEntrypoint.MOD_ID, "brass_gear_plate");
    public static final ResourceId INCOMPLETE_PRECISION_MODULE = ResourceId.of(ExampleRevelEntrypoint.MOD_ID, "incomplete_precision_module");
    public static final ResourceId PRECISION_MODULE = ResourceId.of(ExampleRevelEntrypoint.MOD_ID, "precision_module");

    private ModItems() {
    }

    public static void register() {
        RegistryService registry = RegistryService.INSTANCE;

        registry.registerItem(BRASS_GEAR_PLATE, ItemSettings.builder()
                .flatIcon(BRASS_GEAR_PLATE)
                .build());

        registry.registerItem(INCOMPLETE_PRECISION_MODULE, ItemSettings.builder()
                .maxStackSize(1)
                .flatIcon(INCOMPLETE_PRECISION_MODULE)
                .build());

        registry.registerItem(PRECISION_MODULE, ItemSettings.builder()
                .flatIcon(PRECISION_MODULE)
                .build());

        registry.registerCreativeTab(MAIN_TAB, CreativeTabSettings.builder(
                        "itemGroup." + ExampleRevelEntrypoint.MOD_ID + ".main",
                        PRECISION_MODULE)
                .addEntry(BRASS_GEAR_PLATE, 10)
                .addEntry(PRECISION_MODULE, 20)
                .build());
    }
}
