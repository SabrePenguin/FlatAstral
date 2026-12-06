package com.sabrepenguin.flatastral.mixins;

import hellfirepvp.astralsorcery.common.world.structure.StructureAncientShrine;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Random;

@Mixin(value = StructureAncientShrine.class)
public class MixinStructureAncientShrine {

    @ModifyVariable(
            method="generate(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/World;Ljava/util/Random;)V",
            at=@At("HEAD"),
            argsOnly = true,
            remap = false
    )
    private BlockPos moveUp(BlockPos newPos, BlockPos pos, World world, Random rand) {
        return world.getWorldType() == WorldType.FLAT ? newPos.up(4) : newPos;
    }
}
