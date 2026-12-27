package com.example.createaddon.block;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.data.DataTag;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;
import net.yigitguven.create_shared.api.kinetic.KineticBlockEntityInstance;
import net.yigitguven.create_shared.api.kinetic.KineticContext;

public final class ExampleKineticMillBlockEntity implements KineticBlockEntityInstance {
    private static final String TAG_PROGRESS = "progress";
    private int progress;

    @Override
    public void tickKinetic(WorldAccess world, BlockPos pos, KineticContext kinetic) {
        if (world.isClientSide() || kinetic.isOverstressed() || kinetic.absSpeed() < 16.0f) {
            return;
        }
        progress += (int) Math.max(1.0f, kinetic.absSpeed() / 16.0f);
        if (progress >= 100) {
            progress = 0;
            world.markDirty(pos);
        }
    }

    @Override
    public void onSpeedChanged(WorldAccess world, BlockPos pos, float previousSpeed, float newSpeed) {
        if (!world.isClientSide()) {
            world.syncBlockEntity(pos);
        }
    }

    @Override
    public void save(DataTag tag) {
        tag.putInt(TAG_PROGRESS, progress);
    }

    @Override
    public void load(DataTag tag) {
        this.progress = tag.getInt(TAG_PROGRESS, 0);
    }
}
