package aesh.kai.mixin;

import aesh.kai.BadThrows;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.ExperienceOrb;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static aesh.kai.config.Configs.syncedConfig;

@Mixin(ExperienceOrb.class)
public abstract class BadExperienceOrb {
    @ModifyExpressionValue(
            method = "<init>(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/util/RandomSource;nextDouble()D"
            )
    )
    private double aesh$badOrb(double original) {
        if(!syncedConfig.globalToggle || !syncedConfig.doExperienceOrbLogic) return original;

        return BadThrows.triangleEdgeDistribution(0D, Math.nextDown(1D), syncedConfig.magnitudeScaler);
    }
}
