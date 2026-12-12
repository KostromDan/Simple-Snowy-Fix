/* Disabled until a Minecraft 26.3 port is available.
package dev.kostromdan.mods.simple_snowy_fix.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kostromdan.mods.simple_snowy_fix.SimpleSnowyFixMod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.regions_unexplored.world.level.feature.tree.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(value = {
        LargeJoshuaTreeFeature.class,
        MediumJoshuaTreeFeature.class
}, remap = false)
public class RUJoshuaTreeFeatureMixin {
    // Joshua trees place four branches before the two leaf blocks.
    @WrapOperation(
            method = "placeLeaves",
            slice = @Slice(from = @At(
                    value = "INVOKE",
                    target = "Lnet/regions_unexplored/block/set/NaturalSet;getLeaves()Lnet/minecraft/world/level/block/Block;",
                    ordinal = 0
            )),
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/WorldGenLevel;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"
            )
    )
    private boolean snowOnJoshuaLeaves(WorldGenLevel level, BlockPos pos, BlockState state, int flags, Operation<Boolean> original) {
        boolean placed = original.call(level, pos, state, flags);
        if (placed) {
            SimpleSnowyFixMod.placeSnowOnLeaves(level, pos);
        }
        return placed;
    }
}
*/
