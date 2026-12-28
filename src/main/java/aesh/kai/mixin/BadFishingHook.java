package aesh.kai.mixin;

import aesh.kai.BadThrows;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import static aesh.kai.config.Configs.syncedConfig;

@Mixin(FishingHook.class)
public class BadFishingHook {
    @Redirect(
            method = "<init>(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/Level;II)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/util/RandomSource;triangle(DD)D"
            )
    )
    private double aesh$badHook(RandomSource instance, double mean, double spread) {
        if(!syncedConfig.globalToggle || !syncedConfig.doFishingLogic)
            return instance.triangle(mean, spread);

        final double magnitude = Math.nextDown(spread);
        return BadThrows.triangleEdgeDistribution(mean - magnitude, mean + magnitude, syncedConfig.directionScaler);
    }
}
