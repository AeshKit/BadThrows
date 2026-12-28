package aesh.kai.mixin;

import aesh.kai.BadThrows;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static aesh.kai.config.Configs.syncedConfig;

@Mixin(FishingHook.class)
public abstract class BadFishingHook {
    @ModifyExpressionValue(
            method = "<init>(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/Level;II)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/util/RandomSource;triangle(DD)D"
            )
    )
    private double aesh$badHook(double original) {
        if(!syncedConfig.globalToggle || !syncedConfig.doFishingLogic)
            return original;

        final double magnitude = Math.nextDown(0.0103365);
        final double mean = 0.5F;
        return BadThrows.triangleEdgeDistribution(mean - magnitude, mean + magnitude, syncedConfig.directionScaler);
    }
}
