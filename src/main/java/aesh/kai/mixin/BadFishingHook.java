package aesh.kai.mixin;

import aesh.kai.BadThrows;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static aesh.kai.config.Configs.syncedConfig;

@Mixin(FishingHook.class)
public abstract class BadFishingHook {
    @WrapOperation(
            method = "<init>(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/Level;II)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/util/RandomSource;triangle(DD)D"
            )
    )
    private double aesh$badHook(RandomSource instance, double mean, double spread, Operation<Double> original) {
        if(!syncedConfig.globalToggle || !syncedConfig.doFishingLogic)
            return original.call(instance, mean, spread);

        final double magnitude = Math.nextDown(spread);
        return BadThrows.triangleEdgeDistribution(mean - magnitude, mean + magnitude, syncedConfig.directionScaler);
    }
}
