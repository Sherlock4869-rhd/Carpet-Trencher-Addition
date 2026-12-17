package com.carpet.trencher.addition.mixin;

import com.carpet.trencher.addition.CarpetTrencherAdditionSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if >= 26.4 {
/*
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
*/
//? }

@Mixin(LiquidBlock.class)
public abstract class LiquidBlockMixin {

    @Inject(
            method = "shouldSpreadLiquid",
            at = @At("HEAD"),
            cancellable = true
    )
    private void waterWallLavaProtection(Level level, BlockPos pos, BlockState blockState, CallbackInfoReturnable<Boolean> cir) {
        if (!CarpetTrencherAdditionSettings.waterWallLavaProtection) {
            return;
        }
        if (!blockState.getFluidState().is(FluidTags.LAVA)) {
            return;
        }
        if (isValidWaterloggedStair(level.getBlockState(pos.above())) || isValidWaterloggedStair(level.getBlockState(pos.above(2)))) {
            cir.setReturnValue(true);
        }
    }

    //? if >= 26.4 {
    /*
    @Inject(
            method = "shouldSpreadLiquid",
            at = @At("HEAD"),
            cancellable = true
    )
    private void waterWallBlueIceProtection(Level level, BlockPos pos, BlockState blockState, CallbackInfoReturnable<Boolean> cir) {
        if (!CarpetTrencherAdditionSettings.waterWallBlueIceProtection) {
            return;
        }
        if (!blockState.getFluidState().is(FluidTags.WATER)) {
            return;
        }
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (level.getBlockState(pos.relative(direction)).is(Blocks.BLUE_ICE)) {
                cir.setReturnValue(true);
            }
        }
    }
    */
    //? }

    @Unique
    private static boolean isValidWaterloggedStair(BlockState state) {
        return state.getBlock() instanceof StairBlock
                && state.getValue(StairBlock.HALF) == Half.BOTTOM
                && state.getFluidState().is(FluidTags.WATER);
    }

}