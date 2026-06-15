package net.eli.burner.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class burner_block extends Block {
    public burner_block(Properties properties) {
        super(properties);
    }

    @Override
    public void stepOn(Level pLevel, BlockPos pPos, BlockState pState, Entity pEntity) {
        if (pEntity instanceof LivingEntity) {
            pEntity.hurt(pLevel.damageSources().hotFloor(), 1.00f);
            if (pLevel instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(
                        ParticleTypes.LAVA,
                        pPos.getX() + 0.5D,
                        pPos.getY() + 0.05D,
                        pPos.getZ() + 0.5D,
                        3,
                        0.15D,
                        0.05D,
                        0.15D,
                        0.0D
                );
            }
        }
        super.stepOn(pLevel, pPos, pState, pEntity);
    }
}
