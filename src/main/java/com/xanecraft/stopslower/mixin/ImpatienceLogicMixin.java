
package com.xanecraft.stopslower.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(
    targets = "net.mcreator.itwasmymistake.procedures.ImpatienceLogicProcedure",
    remap = false
)
public class ImpatienceLogicMixin {

    private static int stopslower$sleepCounter = 0;

    @ModifyConstant(
        method = "execute(Lnet/neoforged/bus/api/Event;Lnet/minecraft/world/level/LevelAccessor;)V",
        constant = @Constant(intValue = 1),
        remap = false
    )
    private static int stopslower$slowSleepIncrease(int original) {
        stopslower$sleepCounter++;

        return stopslower$sleepCounter % 3 == 0 ? original : 0;
    }
}

