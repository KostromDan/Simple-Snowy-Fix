/* Disabled until a Minecraft 26.3 port is available.
package dev.kostromdan.mods.simple_snowy_fix.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kostromdan.mods.simple_snowy_fix.SimpleSnowyFixMod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.regions_unexplored.world.level.feature.tree.*;
import net.regions_unexplored.world.level.feature.tree.nether.BrimWillowFeature;
import net.regions_unexplored.world.level.feature.tree.nether.TallBrimWillowFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = {
        AshenTreeFeature.class,
        AspenTreeFeature.class,
        BambooTreeFeature.class,
        BlackwoodTreeFeature.class,
        CobaltShrubFeature.class,
        CypressTreeFeature.class,
        DeadTreeFeature.class,
        EucalyptusTreeFeature.class,
        GiantCypressTreeFeature.class,
        IceSpireFeature.class,
        KapokTreeFeature.class,
        LarchTreeFeature.class,
        LargeSocotraTreeFeature.class,
        LushPineTreeFeature.class,
        MegaBaobabTreeFeature.class,
        PalmTreeFeature.class,
        SakuraTreeFeature.class,
        SmallEucalyptusTreeFeature.class,
        SmallJoshuaTreeFeature.class,
        SmallOakTreeFeature.class,
        SmallSocotraTreeFeature.class,
        StrippedPineTreeFeature.class,
        TreeShrubFeature.class,
        UltraBaobabTreeFeature.class,
        YellowBioshroomShrubFeature.class,
        BrimWillowFeature.class,
        TallBrimWillowFeature.class
}, remap = false)
public class RUTreeFeatureMixin {
    // The features have different leaf placement signatures but share the same setBlock call.
    @WrapOperation(
            method = {"placeLeavesBlock", "placeLeavesBlockWithVines", "placeBrimwoodLeaves", "addVine"},
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/WorldGenLevel;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"
            )
    )
    private boolean snowOnLeaves(WorldGenLevel level, BlockPos pos, BlockState state, int flags, Operation<Boolean> original) {
        boolean placed = original.call(level, pos, state, flags);
        if (placed && !state.isAir()) {
            SimpleSnowyFixMod.placeSnowOnLeaves(level, pos);
        }
        return placed;
    }
}
*/
