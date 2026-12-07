
package com.xanecraft.stopslower.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(
    targets = "net.mcreator.itwasmymistake.procedures.StopSpawnProcedure",
    remap = false
)
public class StopSpawnMixin {

    @ModifyConstant(
        method = "execute(Lnet/neoforged/bus/api/Event;Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V",
        constant = @Constant(doubleValue = 0.2),
        remap = false
    )
    private static double stopslower$slowSpawnIncrease(double original) {
        return original / 3.0;
    }
}

