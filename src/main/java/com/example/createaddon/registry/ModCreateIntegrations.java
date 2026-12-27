package com.example.createaddon.registry;

import com.example.createaddon.ExampleRevelEntrypoint;
import com.example.createaddon.block.ExampleKineticMillBlock;
import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.Vec3;
import net.yigitguven.create_shared.api.CreateIds;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.CreateWorldService;
import net.yigitguven.create_shared.api.logistics.DisplaySourceSpec;
import net.yigitguven.create_shared.api.ponder.PonderSceneSpec;
import net.yigitguven.create_shared.api.ponder.PonderTagSpec;
import net.yigitguven.create_shared.api.processing.HeatLevel;
import net.yigitguven.create_shared.api.processing.HeatSourceSpec;

public final class ModCreateIntegrations {
    private ModCreateIntegrations() {
    }

    public static void register() {
        CreateRegistryService create = CreateRegistryService.INSTANCE;
        String modId = ExampleRevelEntrypoint.MOD_ID;

        // Example heat source (treats magma blocks as kindled)
        create.registerHeatSource(HeatSourceSpec.of(
                ResourceId.minecraft("magma_block"),
                HeatLevel.KINDLED
        ));

        // Display Link source reporting live RPM of the Kinetic Mill
        create.registerDisplaySource(DisplaySourceSpec.of(
                ResourceId.of(modId, "mill_rpm"),
                ExampleKineticMillBlock.ID,
                ctx -> {
                    float rpm = CreateWorldService.INSTANCE.getKineticSpeed(ctx.world(), ctx.sourcePos());
                    return String.format("%.1f RPM", Math.abs(rpm));
                }
        ));

        // Ponder tag & storyboard
        ResourceId tagId = ResourceId.of(modId, "machines");
        create.registerPonderTag(PonderTagSpec.builder(tagId)
                .iconItem(ExampleKineticMillBlock.ID)
                .title("Example Addon Machines")
                .description("Rotational machines added by Example Create Addon.")
                .component(ExampleKineticMillBlock.ID)
                .build());

        create.registerPonderScene(PonderSceneSpec.builder(ResourceId.of(modId, "kinetic_mill_intro"))
                .schematic(ResourceId.of(modId, "kinetic_mill/intro"))
                .component(ExampleKineticMillBlock.ID)
                .tag(tagId)
                .title("Using the Kinetic Mill")
                .storyboard(scene -> {
                    scene.title("kinetic_mill_intro", "Powering the Kinetic Mill");
                    scene.configureBasePlate(0, 0, 5);
                    scene.showBasePlate();
                    scene.idle(10);
                    scene.showSection(new BlockPos(1, 1, 1), new BlockPos(3, 2, 3), Direction.DOWN);
                    scene.setKineticSpeed(new BlockPos(1, 1, 2), new BlockPos(3, 1, 2), 32.0f);
                    scene.showText(80, "Connect rotational power to either shaft side.",
                            new Vec3(2.5, 1.5, 2.5), true, true);
                    scene.idle(90);
                    scene.showControls(50, new Vec3(2.5, 2.0, 2.5), Direction.DOWN, true, false, CreateIds.WRENCH);
                    scene.idle(60);
                    scene.markAsFinished();
                })
                .build());
    }
}
