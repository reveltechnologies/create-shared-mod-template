package com.example.createaddon.block;

import com.example.createaddon.ExampleRevelEntrypoint;
import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.InteractionResult;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.block.BlockSettings;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.CreateWorldService;
import net.yigitguven.create_shared.api.interaction.TooltipStyle;
import net.yigitguven.create_shared.api.interaction.WrenchBehavior;
import net.yigitguven.create_shared.api.interaction.WrenchContext;
import net.yigitguven.create_shared.api.kinetic.Axis;
import net.yigitguven.create_shared.api.kinetic.KineticBlockEntitySettings;
import net.yigitguven.create_shared.api.kinetic.KineticBlockSettings;
import net.yigitguven.create_shared.api.kinetic.KineticType;
import net.yigitguven.create_shared.api.kinetic.ShaftRenderMode;

public final class ExampleKineticMillBlock {
    public static final ResourceId ID = ResourceId.of(ExampleRevelEntrypoint.MOD_ID, "kinetic_mill");

    private ExampleKineticMillBlock() {
    }

    public static void register() {
        CreateRegistryService create = CreateRegistryService.INSTANCE;

        create.registerKineticBlockEntity(ID, KineticBlockEntitySettings.builder(ExampleKineticMillBlockEntity::new)
                .validBlocks(ID)
                .tickServer(true)
                .build());

        BlockSettings base = BlockSettings.builder()
                .strength(3.0f, 6.0f)
                .requiresCorrectToolForDrops()
                .noOcclusion()
                .build();

        create.registerKineticBlock(ID, KineticBlockSettings.builder(base)
                .kineticType(KineticType.SHAFT)
                .renderMode(ShaftRenderMode.SHAFT)
                .defaultAxis(Axis.Z)
                .shaftFaces(Direction.NORTH, Direction.SOUTH)
                .stressImpact(4.0)
                .kineticBlockEntity(ID)
                .wrenchBehavior(new WrenchBehavior() {
                    @Override
                    public InteractionResult onWrenched(WrenchContext ctx) {
                        if (!ctx.world().isClientSide() && ctx.player() != null) {
                            ctx.player().sendActionBar("Kinetic Mill wrenched on " + ctx.face());
                        }
                        return InteractionResult.SUCCESS;
                    }
                })
                .goggleTooltip((world, pos, state, sneaking, tooltip) -> {
                    float rpm = CreateWorldService.INSTANCE.getKineticSpeed(world, pos);
                    tooltip.header("Kinetic Mill");
                    tooltip.stress(4.0f, rpm);
                    if (sneaking) {
                        tooltip.text("Requires 16+ RPM to process", TooltipStyle.GRAY);
                    }
                    return true;
                })
                .build());
    }
}
